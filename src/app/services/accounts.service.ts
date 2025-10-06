import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AccountsService {

  constructor(private http:HttpClient) {
      console.log("services created");
    }
    fetchAllAccounts(term:any)
    {
      const url="http://localhost:8080/api/accounts/customerbyid"
      return this.http.get(`${url}/${term}`)
    }
    changestatus(term:any)
    {
      const url="http://localhost:8080/api/accounts/updatetype"
      return this.http.put(url,term);
    }
    createAccount(account_data:any){
      const url = "http://localhost:8080/api/accounts/add"
      return this.http.post(url,account_data);
    }
}
