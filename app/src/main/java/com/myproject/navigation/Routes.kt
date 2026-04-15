package com.myproject.navigation

sealed class Routes(val route: String) {
    // Scenario 1: New Customer Discovery
    data object Landing : Routes("landing")
    data object Comparison : Routes("comparison")
    data object ProductDetail : Routes("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    data object Eligibility : Routes("eligibility")
    data object ApplicationPersonal : Routes("application_personal")
    data object ApplicationFinancial : Routes("application_financial")
    data object ApplicationReview : Routes("application_review")
    data object ApplicationConfirmation : Routes("application_confirmation/{applicationId}") {
        fun createRoute(applicationId: String) = "application_confirmation/$applicationId"
    }

    // Scenario 2: Status Check
    data object StatusLogin : Routes("status_login")
    data object CustomerLogin : Routes("customer_login")
    data object StatusDashboard : Routes("status_dashboard/{applicationId}") {
        fun createRoute(applicationId: String) = "status_dashboard/$applicationId"
    }
    data object CustomerDashboard : Routes("customer_dashboard")
    data object DocumentUpload : Routes("document_upload/{applicationId}") {
        fun createRoute(applicationId: String) = "document_upload/$applicationId"
    }
    data object Communication : Routes("communication/{applicationId}") {
        fun createRoute(applicationId: String) = "communication/$applicationId"
    }

    // Scenario 3: STP Process
    data object StpEligibility : Routes("stp_eligibility")
    data object ProcessingMethod : Routes("processing_method")
    data object StreamlinedApp : Routes("streamlined_app")
    data object RealtimeProcessing : Routes("realtime_processing/{applicationId}") {
        fun createRoute(applicationId: String) = "realtime_processing/$applicationId"
    }
    data object InstantApproval : Routes("instant_approval/{applicationId}") {
        fun createRoute(applicationId: String) = "instant_approval/$applicationId"
    }
    data object FundDisbursement : Routes("fund_disbursement/{applicationId}") {
        fun createRoute(applicationId: String) = "fund_disbursement/$applicationId"
    }

    // Scenario 4: Manual Review
    data object ManualExplanation : Routes("manual_explanation")
    data object HybridExplanation : Routes("hybrid_explanation")
    data object EnhancedApp : Routes("enhanced_app")
    data object ReviewQueue : Routes("review_queue/{applicationId}") {
        fun createRoute(applicationId: String) = "review_queue/$applicationId"
    }
    data object UnderwriterComm : Routes("underwriter_comm/{applicationId}") {
        fun createRoute(applicationId: String) = "underwriter_comm/$applicationId"
    }
    data object ManualDecision : Routes("manual_decision/{applicationId}") {
        fun createRoute(applicationId: String) = "manual_decision/$applicationId"
    }
}