package com.example.votingmobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.votingmobile.AppContainer
import com.example.votingmobile.presentation.AppViewModelFactory
import com.example.votingmobile.presentation.auth.LoginScreen
import com.example.votingmobile.presentation.auth.LoginViewModel
import com.example.votingmobile.presentation.auth.RegisterScreen
import com.example.votingmobile.presentation.auth.RegisterViewModel
import com.example.votingmobile.presentation.polls.PollDetailsScreen
import com.example.votingmobile.presentation.polls.PollDetailsViewModel
import com.example.votingmobile.presentation.polls.PollListScreen
import com.example.votingmobile.presentation.polls.PollListViewModel
import com.example.votingmobile.presentation.profile.ProfileScreen
import com.example.votingmobile.presentation.profile.ProfileViewModel
import com.example.votingmobile.presentation.results.ResultsScreen
import com.example.votingmobile.presentation.results.ResultsViewModel
import com.example.votingmobile.presentation.vote.VoteScreen
import com.example.votingmobile.presentation.vote.VoteViewModel

object Screen {
    const val Login = "login"
    const val Register = "register"
    const val PollList = "polls"
    const val PollDetails = "polls/{pollId}"
    const val Vote = "vote/{pollId}"
    const val Results = "results/{pollId}"
    const val Profile = "profile"

    fun pollDetails(pollId: Long) = "polls/$pollId"
    fun vote(pollId: Long) = "vote/$pollId"
    fun results(pollId: Long) = "results/$pollId"
}

@Composable
fun AppNavHost(container: AppContainer) {
    val navController = rememberNavController()
    val factory = remember(container) { AppViewModelFactory(container) }
    val startDestination = if (container.sessionStorage.hasSession()) Screen.PollList else Screen.Login

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login) {
            val viewModel: LoginViewModel = viewModel(factory = factory)
            LoginScreen(
                viewModel = viewModel,
                onRegisterClick = { navController.navigate(Screen.Register) },
                onSuccess = {
                    navController.navigate(Screen.PollList) {
                        popUpTo(Screen.Login) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Register) {
            val viewModel: RegisterViewModel = viewModel(factory = factory)
            RegisterScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onSuccess = {
                    navController.navigate(Screen.PollList) {
                        popUpTo(Screen.Login) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.PollList) {
            val viewModel: PollListViewModel = viewModel(factory = factory)
            PollListScreen(
                viewModel = viewModel,
                onPollClick = { pollId -> navController.navigate(Screen.pollDetails(pollId)) },
                onProfileClick = { navController.navigate(Screen.Profile) }
            )
        }

        composable(
            route = Screen.PollDetails,
            arguments = listOf(navArgument("pollId") { type = NavType.LongType })
        ) { backStackEntry ->
            val pollId = backStackEntry.arguments?.getLong("pollId") ?: 0L
            val viewModel: PollDetailsViewModel = viewModel(factory = factory)
            PollDetailsScreen(
                viewModel = viewModel,
                pollId = pollId,
                onBackClick = { navController.popBackStack() },
                onVoteClick = { navController.navigate(Screen.vote(pollId)) },
                onResultsClick = { navController.navigate(Screen.results(pollId)) }
            )
        }

        composable(
            route = Screen.Vote,
            arguments = listOf(navArgument("pollId") { type = NavType.LongType })
        ) { backStackEntry ->
            val pollId = backStackEntry.arguments?.getLong("pollId") ?: 0L
            val viewModel: VoteViewModel = viewModel(factory = factory)
            VoteScreen(
                viewModel = viewModel,
                pollId = pollId,
                onBackClick = { navController.popBackStack() },
                onVoteSubmitted = { navController.navigate(Screen.results(pollId)) }
            )
        }

        composable(
            route = Screen.Results,
            arguments = listOf(navArgument("pollId") { type = NavType.LongType })
        ) { backStackEntry ->
            val pollId = backStackEntry.arguments?.getLong("pollId") ?: 0L
            val viewModel: ResultsViewModel = viewModel(factory = factory)
            ResultsScreen(
                viewModel = viewModel,
                pollId = pollId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile) {
            val viewModel: ProfileViewModel = viewModel(factory = factory)
            ProfileScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login) {
                        popUpTo(Screen.PollList) { inclusive = true }
                    }
                }
            )
        }
    }
}
