package org.riezki.nutrisports

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.mp.KoinPlatformTools
import org.riezki.nutrisports.admin_panel.AdminPanelViewModel
import org.riezki.nutrisports.auth.AuthViewModel
import org.riezki.nutrisports.data.AdminRepositoryImpl
import org.riezki.nutrisports.data.CustomerRepositoryImpl
import org.riezki.nutrisports.data.ProductRepositoryImpl
import org.riezki.nutrisports.data.domain.AdminRepository
import org.riezki.nutrisports.data.domain.CustomerRepository
import org.riezki.nutrisports.data.domain.ProductRepository
import org.riezki.nutrisports.home.HomeGraphViewModel
import org.riezki.nutrisports.manage_product.ManageProductViewModel
import org.riezki.nutrisports.profile.ProfileScreenVIewModel

/**
 * @author riezky maisyar
 */

val sharedModule = module {
    singleOf(::CustomerRepositoryImpl) { bind<CustomerRepository>() }
    single { ProductRepositoryImpl() } bind ProductRepository::class
    singleOf(::AdminRepositoryImpl) { bind<AdminRepository>() }
    viewModelOf(::AuthViewModel)
    viewModelOf(::HomeGraphViewModel)
    viewModelOf(::ProfileScreenVIewModel)
    viewModelOf(::ManageProductViewModel)
    viewModelOf(::AdminPanelViewModel)
}

fun initializeKoin(
    config: (KoinApplication.() -> Unit)? = null
) {
    if (KoinPlatformTools.defaultContext().getOrNull() != null) return
    startKoin {
        config?.invoke(this)
        modules(sharedModule)
    }
}