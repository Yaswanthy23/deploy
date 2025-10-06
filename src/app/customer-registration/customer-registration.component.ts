import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Reguser } from '../interfaces/reguser';
import { UsersService } from '../services/users.service';
import { Regcustomer } from '../interfaces/regcustomer';
import { CustomersService } from '../services/customers.service';
import { Route, Router } from '@angular/router';

@Component({
  selector: 'app-customer-registration',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './customer-registration.component.html',
  styleUrl: './customer-registration.component.css'
})
export class CustomerRegistrationComponent {
userdata:any;
  customerForm:FormGroup;
  constructor(private fb:FormBuilder,private userservices:UsersService,private CustomersService:CustomersService,private router:Router){
    this.customerForm = this.fb.group({ 
  
    username: ['', [Validators.required, Validators.minLength(6)]],
    password: ['', [
      Validators.required,
      Validators.pattern('^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$')
    ]],
    firstname: ['', Validators.required],
    lastname: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    phone: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],
    address: ['', Validators.required],
    city: ['', Validators.required],
    state: ['', Validators.required],
    code: ['', Validators.required],
    ssn: ['', [Validators.required, Validators.pattern('^[0-9]{12}$')]]
  });
}

 

  onSubmit() {
    if (this.customerForm.valid) {
      const use = this.userservices.getUser();
      var reguser:Reguser={
        username: this.customerForm.value.username,
        password: this.customerForm.value.password,
        firstname: this.customerForm.value.firstname,
        lastname: this.customerForm.value.lastname,
        email: this.customerForm.value.email,
        phone:this.customerForm.value.phone,
        role_id: 3,
        modified_by: use.username,
        useridwhomodify:use.user_id
      }
      this.register(reguser);
    } 
  }
  
  register(data:any)
  {
    console.log(data);
    this.userservices.registeruser(data).subscribe((Data:any)=>{
      this.userdata=Data;
      if(Data.user_id==0)
      {
        alert(Data.message);
      }
      else
      {
      this.customerreg(this.userdata.user_id);
      }

    })
  }
  
  customerreg(data:any)
  {
    const user = this.userservices.getUser();
    const regcust:Regcustomer={
      userid: data,
      address: this.customerForm.value.address,
      city: this.customerForm.value.city,
      state: this.customerForm.value.state,
      code: this.customerForm.value.code,
      userIdchange: user.user_id,
      modified_by: user.username,
      ssn: this.customerForm.value.ssn
    }
    console.log()
    this.register1(regcust);
  }
  register1(data:any)
  {
    this.CustomersService.registercust(data).subscribe((data:any)=>{
      alert(JSON.stringify(data))
      if(data.cust_id!=0)
      {
      this.router.navigate(['CustomerManagement'])
      }
      
    })
  }


  get f() {
    return this.customerForm.controls;
  }
}
