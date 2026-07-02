import flow.CoverageFlow
import com.kms.katalon.core.util.KeywordUtil

// 1. Konversi tipe data dari CSV
int expectedStatusCode = Integer.parseInt(expectedStatus.toString())

// 2. Eksekusi Flow dan tangkap pesan error (jika ada)
String errorMessage = CoverageFlow.executeDynamicCoverage(testType, description, email, password, tokenStatus, invoiceId, expectedStatusCode)

// 3. Soft Assertion Evaluation di level paling luar
if (errorMessage != null) {
    KeywordUtil.markFailed(errorMessage)
}