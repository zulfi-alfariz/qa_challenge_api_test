package flow

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil
import groovy.json.JsonBuilder
import internal.GlobalVariable
import utils.ApiUtils
import utils.AssertionUtils

class CoverageFlow {

    static String executeDynamicCoverage(String testType, String desc, String email, String password, String tokenStatus, String invoiceId, int expectedStatus) {
        KeywordUtil.logInfo("--- EXECUTE SCENARIO: ${desc} ---")

        // 1. Setup Token Dinamis
        String activeToken = null
        if (tokenStatus == "valid") activeToken = GlobalVariable.bearerToken
        if (tokenStatus == "invalid") activeToken = "eyJhbGciOiJIUzI1NiJ9.invalid.token"

        def request
        def response

        // 2. Routing Logic berdasarkan kolom testType dari CSV
        switch (testType) {
            case "login":
                def payload = [:]
                if (email != "empty") payload.put("email", email)
                if (password != "empty") payload.put("password", password)
                
                String body = (email == "empty" && password == "empty") ? "{}" : new JsonBuilder(payload).toString()
                request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/users/login", "POST", null, body)
                response = WS.sendRequest(request)
                
                if (response.getStatusCode() == 200) {
                    GlobalVariable.bearerToken = ApiUtils.parseBody(response).token
                }
                break
                
            case "getList":
                request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices", "GET", activeToken)
                response = ApiUtils.sendWithRetry(request)
                break
                
            case "getDetail":
                request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices/${invoiceId}", "GET", activeToken)
                response = WS.sendRequest(request)
                if (response.getStatusCode() == 500) response = ApiUtils.sendWithRetry(request)
                break
                
            case "unbilled":
                request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/invoices/unbilled/summary", "GET", activeToken)
                response = WS.sendRequest(request)
                break
                
            default:
                String errorMsg = "Test Type tidak dikenali di CSV: ${testType}"
                KeywordUtil.logInfo("❌ " + errorMsg)
                return errorMsg
        }

        // 3. Kembalikan hasil asersi ke Test Case
        return AssertionUtils.verifyCoverageStatus(desc, expectedStatus, response.getStatusCode(), response.getResponseText())
    }
}