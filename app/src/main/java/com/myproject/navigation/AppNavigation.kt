package com.myproject.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.myproject.ui.screens.landing.LandingScreen
import com.myproject.ui.screens.comparison.ComparisonScreen
import com.myproject.ui.screens.productdetail.ProductDetailScreen
import com.myproject.ui.screens.eligibility.EligibilityScreen
import com.myproject.ui.screens.applicationpersonal.ApplicationPersonalScreen
import com.myproject.ui.screens.applicationfinancial.ApplicationFinancialScreen
import com.myproject.ui.screens.applicationreview.ApplicationReviewScreen
import com.myproject.ui.screens.applicationconfirmation.ApplicationConfirmationScreen
import com.myproject.ui.screens.statuslogin.StatusLoginScreen
import com.myproject.ui.screens.customerlogin.CustomerLoginScreen
import com.myproject.ui.screens.statusdashboard.StatusDashboardScreen
import com.myproject.ui.screens.customerdashboard.CustomerDashboardScreen
import com.myproject.ui.screens.documentupload.DocumentUploadScreen
import com.myproject.ui.screens.communication.CommunicationScreen
import com.myproject.ui.screens.stpeligibility.StpEligibilityScreen
import com.myproject.ui.screens.processingmethod.ProcessingMethodScreen
import com.myproject.ui.screens.streamlinedapp.StreamlinedAppScreen
import com.myproject.ui.screens.realtimeprocessing.RealtimeProcessingScreen
import com.myproject.ui.screens.instantapproval.InstantApprovalScreen
import com.myproject.ui.screens.funddisbursement.FundDisbursementScreen
import com.myproject.ui.screens.manualexplanation.ManualExplanationScreen
import com.myproject.ui.screens.hybridexplanation.HybridExplanationScreen
import com.myproject.ui.screens.enhancedapp.EnhancedAppScreen
import com.myproject.ui.screens.reviewqueue.ReviewQueueScreen
import com.myproject.ui.screens.underwritercomm.UnderwriterCommScreen
import com.myproject.ui.screens.manualdecision.ManualDecisionScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Landing.route,
        modifier = modifier
    ) {
        // Scenario 1: New Customer Discovery
        composable(Routes.Landing.route) {
            LandingScreen(
                viewModel = hiltViewModel(),
                onNavigateToEligibility = { navController.navigate(Routes.Eligibility.route) },
                onNavigateToComparison = { navController.navigate(Routes.Comparison.route) }
            )
        }

        composable(Routes.Comparison.route) {
            ComparisonScreen(
                viewModel = hiltViewModel(),
                onNavigateToProductDetail = { productId ->
                    navController.navigate(Routes.ProductDetail.createRoute(productId))
                },
                onNavigateToEligibility = { navController.navigate(Routes.Eligibility.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) {
            ProductDetailScreen(
                viewModel = hiltViewModel(),
                onNavigateToEligibility = { navController.navigate(Routes.Eligibility.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.Eligibility.route) {
            EligibilityScreen(
                viewModel = hiltViewModel(),
                onNavigateToPersonalInfo = { navController.navigate(Routes.ApplicationPersonal.route) },
                onNavigateToStpEligibility = { navController.navigate(Routes.StpEligibility.route) },
                onNavigateToManualExplanation = { navController.navigate(Routes.ManualExplanation.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ApplicationPersonal.route) {
            ApplicationPersonalScreen(
                viewModel = hiltViewModel(),
                onNavigateToFinancialInfo = { navController.navigate(Routes.ApplicationFinancial.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ApplicationFinancial.route) {
            ApplicationFinancialScreen(
                viewModel = hiltViewModel(),
                onNavigateToReview = { navController.navigate(Routes.ApplicationReview.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ApplicationReview.route) {
            ApplicationReviewScreen(
                viewModel = hiltViewModel(),
                onNavigateToConfirmation = { applicationId ->
                    navController.navigate(Routes.ApplicationConfirmation.createRoute(applicationId)) {
                        popUpTo(Routes.Landing.route) { inclusive = false }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.ApplicationConfirmation.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            ApplicationConfirmationScreen(
                viewModel = hiltViewModel(),
                onNavigateToStatusDashboard = { applicationId ->
                    navController.navigate(Routes.StatusDashboard.createRoute(applicationId))
                },
                onNavigateToLanding = {
                    navController.navigate(Routes.Landing.route) {
                        popUpTo(Routes.Landing.route) { inclusive = true }
                    }
                }
            )
        }

        // Scenario 2: Status Check
        composable(Routes.StatusLogin.route) {
            StatusLoginScreen(
                viewModel = hiltViewModel(),
                onNavigateToStatusDashboard = { applicationId ->
                    navController.navigate(Routes.StatusDashboard.createRoute(applicationId))
                },
                onNavigateToCustomerLogin = { navController.navigate(Routes.CustomerLogin.route) }
            )
        }

        composable(Routes.CustomerLogin.route) {
            CustomerLoginScreen(
                viewModel = hiltViewModel(),
                onNavigateToCustomerDashboard = {
                    navController.navigate(Routes.CustomerDashboard.route)
                },
                onNavigateToStatusLogin = { navController.navigate(Routes.StatusLogin.route) }
            )
        }

        composable(
            route = Routes.StatusDashboard.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            StatusDashboardScreen(
                viewModel = hiltViewModel(),
                onNavigateToDocumentUpload = { applicationId ->
                    navController.navigate(Routes.DocumentUpload.createRoute(applicationId))
                },
                onNavigateToCommunication = { applicationId ->
                    navController.navigate(Routes.Communication.createRoute(applicationId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CustomerDashboard.route) {
            CustomerDashboardScreen(
                viewModel = hiltViewModel(),
                onNavigateToStatusDashboard = { applicationId ->
                    navController.navigate(Routes.StatusDashboard.createRoute(applicationId))
                },
                onNavigateToNewApplication = { navController.navigate(Routes.Landing.route) }
            )
        }

        composable(
            route = Routes.DocumentUpload.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            DocumentUploadScreen(
                viewModel = hiltViewModel(),
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.Communication.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            CommunicationScreen(
                viewModel = hiltViewModel(),
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Scenario 3: STP Process
        composable(Routes.StpEligibility.route) {
            StpEligibilityScreen(
                viewModel = hiltViewModel(),
                onNavigateToProcessingMethod = { navController.navigate(Routes.ProcessingMethod.route) },
                onNavigateToStreamlinedApp = { navController.navigate(Routes.StreamlinedApp.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ProcessingMethod.route) {
            ProcessingMethodScreen(
                viewModel = hiltViewModel(),
                onNavigateToStreamlinedApp = { navController.navigate(Routes.StreamlinedApp.route) },
                onNavigateToEnhancedApp = { navController.navigate(Routes.EnhancedApp.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.StreamlinedApp.route) {
            StreamlinedAppScreen(
                viewModel = hiltViewModel(),
                onNavigateToRealtimeProcessing = { applicationId ->
                    navController.navigate(Routes.RealtimeProcessing.createRoute(applicationId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.RealtimeProcessing.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            RealtimeProcessingScreen(
                viewModel = hiltViewModel(),
                onNavigateToInstantApproval = { applicationId ->
                    navController.navigate(Routes.InstantApproval.createRoute(applicationId)) {
                        popUpTo(Routes.Landing.route) { inclusive = false }
                    }
                }
            )
        }

        composable(
            route = Routes.InstantApproval.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            InstantApprovalScreen(
                viewModel = hiltViewModel(),
                onNavigateToFundDisbursement = { applicationId ->
                    navController.navigate(Routes.FundDisbursement.createRoute(applicationId))
                },
                onNavigateToLanding = {
                    navController.navigate(Routes.Landing.route) {
                        popUpTo(Routes.Landing.route) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.FundDisbursement.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            FundDisbursementScreen(
                viewModel = hiltViewModel(),
                onNavigateToCustomerDashboard = {
                    navController.navigate(Routes.CustomerDashboard.route) {
                        popUpTo(Routes.Landing.route) { inclusive = false }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Scenario 4: Manual Review
        composable(Routes.ManualExplanation.route) {
            ManualExplanationScreen(
                viewModel = hiltViewModel(),
                onNavigateToHybridExplanation = { navController.navigate(Routes.HybridExplanation.route) },
                onNavigateToEnhancedApp = { navController.navigate(Routes.EnhancedApp.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.HybridExplanation.route) {
            HybridExplanationScreen(
                viewModel = hiltViewModel(),
                onNavigateToEnhancedApp = { navController.navigate(Routes.EnhancedApp.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.EnhancedApp.route) {
            EnhancedAppScreen(
                viewModel = hiltViewModel(),
                onNavigateToReviewQueue = { applicationId ->
                    navController.navigate(Routes.ReviewQueue.createRoute(applicationId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.ReviewQueue.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            ReviewQueueScreen(
                viewModel = hiltViewModel(),
                onNavigateToUnderwriterComm = { applicationId ->
                    navController.navigate(Routes.UnderwriterComm.createRoute(applicationId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.UnderwriterComm.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            UnderwriterCommScreen(
                viewModel = hiltViewModel(),
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.ManualDecision.route,
            arguments = listOf(navArgument("applicationId") { type = NavType.StringType })
        ) {
            ManualDecisionScreen(
                viewModel = hiltViewModel(),
                onNavigateToFundDisbursement = { applicationId ->
                    navController.navigate(Routes.FundDisbursement.createRoute(applicationId))
                },
                onNavigateToCustomerDashboard = {
                    navController.navigate(Routes.CustomerDashboard.route) {
                        popUpTo(Routes.Landing.route) { inclusive = false }
                    }
                }
            )
        }
    }
}