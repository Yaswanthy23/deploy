import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Regcustomer } from '../interfaces/regcustomer';

@Injectable({
  providedIn: 'root'
})
export class CustomersService {

   constructor(private http:HttpClient) {
      console.log("services created");
    }
    registercust(data:Regcustomer)
    {
      const url = "http://localhost:8080/api/customers/add"
      return this.http.post(url,data);
    }

    fetchAllCustomers(){
      console.log("called all users");
    const url = "http://localhost:8080/api/customers/findall"
    return this.http.get(`${url}`)
    }
    modifyCustomerbyManager(update:any){
      const url = "http://localhost:8080/api/customers/updatebyid"
      return this.http.put(url,update)
    }
}
