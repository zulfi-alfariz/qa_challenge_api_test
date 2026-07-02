package flow

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import utils.ApiUtils
import utils.AssertionUtils

class InvoiceFlow {

    static def getInvoiceList() {
        def request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices", "GET", GlobalVariable.bearerToken)
        def response = ApiUtils.sendWithRetry(request)
        WS.verifyResponseStatusCode(response, 200)
        return ApiUtils.parseBody(response)
    }

	static List<String> validateListVersusDetail() {
		KeywordUtil.logInfo("--- Mengeksekusi Validasi List vs Detail ---")
		def listInvoices = getInvoiceList()
		List<String> errors = [] // buat keranjang/list error

		listInvoices.each { listData ->
			def reqDetail = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices/${listData.id}", "GET", GlobalVariable.bearerToken)
			def resDetail = ApiUtils.sendWithRetry(reqDetail)
			
			if (resDetail.getStatusCode() == 200) {
				def detailData = ApiUtils.parseBody(resDetail)
				AssertionUtils.verifyInvoiceData(listData, detailData, errors) // lempar list ke utils
			} else {
				String msg = "Gagal fetch detail ID ${listData.id}"
				KeywordUtil.logInfo("❌ " + msg)
				errors.add(msg)
			}
		}
		return errors // balikin list ke test case
	}

	static List<String> validateUnbilledSummary() {
		KeywordUtil.logInfo("--- Mengeksekusi Validasi Business Logic ---")
		def listInvoices = getInvoiceList()
		List<String> errors = []

		def pendingInvoices = listInvoices.findAll { it.status == "PENDING" }
		double calculatedTotal = pendingInvoices.sum { it.totalAmount != null ? it.totalAmount : 0 }
		double calculatedTax = calculatedTotal * 1.1

		def reqSummary = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices/unbilled/summary", "GET", GlobalVariable.bearerToken)
		def resSummary = ApiUtils.sendWithRetry(reqSummary)
		
		def summaryData = ApiUtils.parseBody(resSummary)
		AssertionUtils.verifyBusinessLogic(calculatedTotal, summaryData.totalUnbilled, calculatedTax, summaryData.unbilledAfterTax, errors)
		
		return errors
	}
}