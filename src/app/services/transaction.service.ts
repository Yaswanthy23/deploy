import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TransactionService {
  trasaction_page_variable = null;
  
  private apiUrl = 'http://localhost:8080/api/transactions';

  constructor(private http: HttpClient) {}


  getTransactionsByAccountId(Id:number){
    const url = 'http://localhost:8080/api/transactions/accountbyid';
    return this.http.get(`${url}/${Id}`)
  }

  getCustIdByUserId(Id:number){
    const url = 'http://localhost:8080/api/customers/checkCustomer'
    return this.http.get(`${url}/${Id}`);
  }
  fetchallaccounts(Id:number)
  {
    const url = 'http://localhost:8080/api/accounts/customerbyid'
    return this.http.get(`${url}/${Id}`);
  }
  posttransfer(data:any)
  {
    const url = 'http://localhost:8080/api/transactions/add'
    return this.http.post(url,data);
  }
  getTheVariableFromTransaction(id:any){
    this.trasaction_page_variable = id;
  }
}
