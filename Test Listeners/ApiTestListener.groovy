import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.util.KeywordUtil

class ApiTestListener {
	
    @BeforeTestCase
    def sampleBeforeTestCase(TestCaseContext testCaseContext) {
        // Logika split() langsung digabung ke dalam parameter logInfo
        KeywordUtil.logInfo("==================================================")
        KeywordUtil.logInfo("▶ START: " + testCaseContext.getTestCaseId().split('/').last().replaceAll('_', ' '))
        KeywordUtil.logInfo("==================================================")
    }

    @AfterTestCase
    def sampleAfterTestCase(TestCaseContext testCaseContext) {
        // Evaluasi kondisi langsung dilakukan tanpa menyimpan variabel 'status'
        if (testCaseContext.getTestCaseStatus() == 'PASSED') {
            KeywordUtil.logInfo("✅ END (PASSED): " + testCaseContext.getTestCaseId().split('/').last().replaceAll('_', ' '))
        } else {
            KeywordUtil.logInfo("❌ END (FAILED): " + testCaseContext.getTestCaseId().split('/').last().replaceAll('_', ' '))
        }
        KeywordUtil.logInfo("==================================================\n")
    }
}