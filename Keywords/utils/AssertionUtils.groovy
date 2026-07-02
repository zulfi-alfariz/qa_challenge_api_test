package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

class AssertionUtils {

    static void verifyInvoiceData(def listData, def detailData, List<String> errorList) {
        boolean failed = false
        if (listData.totalAmount != detailData.totalAmount) {
            String msg = "GAP [${listData.id}]: totalAmount List(${listData.totalAmount}) vs Detail(${detailData.totalAmount})"
            KeywordUtil.logInfo("❌ " + msg)
            errorList.add(msg)
            failed = true
        }
        if (listData.date != detailData.date) {
            String msg = "GAP [${listData.id}]: date List(${listData.date}) vs Detail(${detailData.date})"
            KeywordUtil.logInfo("❌ " + msg)
            errorList.add(msg)
            failed = true
        }
        if (!failed) KeywordUtil.markPassed("Data ID ${listData.id} MATCH.")
    }

    static void verifyBusinessLogic(double expTotal, double actTotal, double expTax, double actTax, List<String> errorList) {
        if (Math.abs(expTotal - actTotal) > 0.01) {
            String msg = "LOGIC ERROR [Total]: Expected ${expTotal}, Actual ${actTotal}"
            KeywordUtil.logInfo("❌ " + msg)
            errorList.add(msg)
        } else {
            KeywordUtil.markPassed("Total Unbilled Valid: ${expTotal}")
        }

        if (Math.abs(expTax - actTax) > 0.01) {
            String msg = "LOGIC ERROR [Tax]: Expected ${expTax}, Actual ${actTax}"
            KeywordUtil.logInfo("❌ " + msg)
            errorList.add(msg)
        } else {
            KeywordUtil.markPassed("Pajak Valid: ${expTax}")
        }
    }

	
	static String verifyCoverageStatus(String description, int expected, int actual, String responseBody) {
		if (expected == actual) {
			KeywordUtil.markPassed("PASSED: ${description}. (Status: ${actual})")
			return null
		} else {
			// Catat ke log sebagai info agar mudah dibaca, lalu kembalikan pesannya
			String msg = "FAILED: ${description}. Expected: ${expected}, Actual: ${actual}. Response: ${responseBody}"
			KeywordUtil.logInfo("❌ " + msg)
			return msg
		}
	}
}