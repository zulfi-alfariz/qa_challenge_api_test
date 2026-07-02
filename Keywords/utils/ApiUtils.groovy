package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil
import groovy.json.JsonSlurper

class ApiUtils {
    
    static RequestObject buildRequest(String url, String method, String token = null, String body = null) {
        RequestObject ro = new RequestObject("dynamicRequest")
        ro.setRestUrl(url)
        ro.setRestRequestMethod(method)
        
        if (token) {
            ro.getHttpHeaderProperties().add(new TestObjectProperty("Authorization", ConditionType.EQUALS, "Bearer " + token))
        }
        if (body) {
            ro.getHttpHeaderProperties().add(new TestObjectProperty("Content-Type", ConditionType.EQUALS, "application/json"))
            ro.setBodyContent(new HttpTextBodyContent(body))
        }
        return ro
    }

    static def sendWithRetry(RequestObject request, int maxRetries = 5) {
        for (int i = 0; i < maxRetries; i++) {
            def response = WS.sendRequest(request)
            if (response.getStatusCode() != 500) {
                return response
            }
            KeywordUtil.logInfo("Retry ke-${i+1} akibat Server 500...")
            sleep(1000)
        }
        return WS.sendRequest(request)
    }

    static def parseBody(def response) {
        return new JsonSlurper().parseText(response.getResponseText())
    }
}