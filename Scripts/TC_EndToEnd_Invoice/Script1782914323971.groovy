import com.kms.katalon.core.util.KeywordUtil
import flow.LoginFlow
import flow.InvoiceFlow

List<String> testCaseErrors = [] // Keranjang utama

// 1. Eksekusi Login 
LoginFlow.executeLogin()

// 2. Kumpulkan Error dari List vs Detail
testCaseErrors.addAll(InvoiceFlow.validateListVersusDetail())

// 3. Kumpulkan Error dari Business Logic
testCaseErrors.addAll(InvoiceFlow.validateUnbilledSummary())

// 4. SOFT ASSERTION EVALUATION
if (!testCaseErrors.isEmpty()) {
    // Akan menghasilkan 1 Reason bersih tanpa spam di tengah-tengah step
    KeywordUtil.markFailed("Ditemukan " + testCaseErrors.size() + " Bug/Anomali pada API:\n- " + testCaseErrors.join("\n- "))
} else {
    KeywordUtil.markPassed("Semua data tervalidasi dengan sempurna")
}