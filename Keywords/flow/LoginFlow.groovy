package flow

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil
import groovy.json.JsonBuilder
import internal.GlobalVariable
import utils.ApiUtils

class LoginFlow {

    static void executeLogin() {
        KeywordUtil.logInfo("--- Mengeksekusi Login Flow ---")
        
        // Membaca kredensial dari Profile
        String payload = new JsonBuilder([
            email: GlobalVariable.validEmail, 
            password: GlobalVariable.validPassword
        ]).toString()
        
        def request = ApiUtils.buildRequest("${GlobalVariable.baseUrl}/users/login", "POST", null, payload)
        def response = WS.sendRequest(request)
        
        WS.verifyResponseStatusCode(response, 200)
        
        // Menyimpan token ke Global Variable untuk dipakai flow lain
        GlobalVariable.bearerToken = ApiUtils.parseBody(response).token
        KeywordUtil.logInfo("Login Berhasil. Token tersimpan di sesi ini.")
    }
}