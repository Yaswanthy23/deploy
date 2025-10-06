import { Routes } from '@angular/router';
import { AdminProfileComponent } from './admin-profile/admin-profile.component';
import { AdminUsermanagementComponent } from './admin-usermanagement/admin-usermanagement.component';
import { LoginComponent } from './login/login.component';
import { AdminLogsComponent } from './admin-logs/admin-logs.component';
import { AccountRegistrationComponent } from './account-registration/account-registration.component';
import { RegistrationComponent } from './registration/registration.component';

import { ManagerCustomermanagementComponent } from './manager-customermanagement/manager-customermanagement.component';
import { ManagerProfileComponent } from './manager-profile/manager-profile.component';
import { CustomerRegistrationComponent } from './customer-registration/customer-registration.component';
import { AccountManagementComponent } from './account-management/account-management.component';
import { PasswordUpdateComponent } from './password-update/password-update.component';
import { CustomerProfileComponent } from './customer-profile/customer-profile.component';
import { CustomerDashboardComponent } from './customer-dashboard/customer-dashboard.component';
import { CustomerAccountsComponent } from './customer-accounts/customer-accounts.component';
import { AdminDashboardComponent } from './admin-dashboard/admin-dashboard.component';
import { TransactionHistoryComponent } from './transaction-history/transaction-history.component';
import { TransactionComponent } from './transaction/transaction.component';
import { CustomerTranscationComponent } from './customer-transcation/customer-transcation.component';
import { CustTransHistComponent } from './cust-trans-hist/cust-trans-hist.component';
import { ManagerDashboardComponent } from './manager-dashboard/manager-dashboard.component';

export const routes: Routes = [

    {
        path:'',
        component:LoginComponent

    },
    {
        path:'adminDashboard',
        component:AdminDashboardComponent

    },

    {
        path:"profile",
        component:AdminProfileComponent
    },
    {
        path:"UserManagement",
        component:AdminUsermanagementComponent
    },
    {
        path:"Logs",
        component:AdminLogsComponent
    },
    {
        path:"AccountsRegistration",
        component:AccountRegistrationComponent
    },
    {
        path:"UserRegistration",
        component:RegistrationComponent
    },
    {
        path:"ManagerProfile",
        component:ManagerProfileComponent,
    },
    {
        path:"CustomerManagement",
        component:ManagerCustomermanagementComponent,
        
    },
    {
        path:"ManagerDashboard",
        component:ManagerDashboardComponent
    },
    {
        path:"CustomerRegisteration",
        component:CustomerRegistrationComponent
    },
    {
        path:"AccountManagement",
        component:AccountManagementComponent
    },
    {
        path:"UserRegistration",
        component:RegistrationComponent
    },
    {
        path:"PasswordReset",
        component:PasswordUpdateComponent
    },
    {
        path:"customerprofile",
        component:CustomerProfileComponent
    },
    {
        path:"CustomerDashboard",
        component:CustomerDashboardComponent
    },
    {
        path:"CustomerAccounts",
        component:CustomerAccountsComponent
    },
{
    path:"TransactionHistory",
    component:TransactionHistoryComponent
},
{
    path:"Transaction",
    component:TransactionComponent
},
{
    path:"CustomerTranscation",
    component:CustomerTranscationComponent
},
{
    path:"CustTransHist",
    component:CustTransHistComponent
}
  
];
