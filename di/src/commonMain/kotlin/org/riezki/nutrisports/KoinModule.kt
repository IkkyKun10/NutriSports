package org.riezki.nutrisports

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.riezki.nutrisports.auth.AuthViewModel
import org.riezki.nutrisports.data.CustomerRepositoryImpl
import org.riezki.nutrisports.data.domain.CustomerRepository
import org.riezki.nutrisports.home.HomeGraphViewModel
import org.riezki.nutrisports.profile.ProfileScreenVIewModel

/**
 * @author riezky maisyar
 */

val sharedModule = module {
    singleOf(::CustomerRepositoryImpl) { bind<CustomerRepository>() }
    viewModelOf(::AuthViewModel)
    viewModelOf(::HomeGraphViewModel)
    viewModelOf(::ProfileScreenVIewModel)
}

fun initializeKoin(
    config: (KoinApplication.() -> Unit)? = null
) {
    startKoin {
        config?.invoke(this)
        modules(sharedModule)
    }
}