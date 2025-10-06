import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { User } from '../interfaces/User';
import { Reguser } from '../interfaces/reguser';


@Injectable({
  providedIn: 'root'
})
export class UsersService {
  private userKey = 'user';
  user_details_after_login:any;
  constructor(private http:HttpClient) {
    console.log("services created");
  }
  getUser(): any | null {
    const str = localStorage.getItem(this.userKey);
    if (!str) { return null; }
    try {
      return JSON.parse(str);
    } catch (e) {
      console.error('Error parsing user JSON', e);
      return null;
    }
  }
  registeruser(data:Reguser)
  {
    console.log("from services");
    console.log(data);
    const url = "http://localhost:8080/api/user/register"
    return this.http.post(url,data);
  }
  Login(user:User){
    const url = "http://localhost:8080/api/user/login/"
    console.log("login successfull")
    
    console.log(this.http.post(url,user))
    return this.http.post(url,user)
  }
  fetchingUserDetails(Id:number){
    const url = "http://localhost:8080/api/user/findbyid"
    return this.http.get(`${url}/${Id}`)
  }
  fetchAllUsers()
  {
    console.log("called all users");
    const url = "http://localhost:8080/api/user/findall"
    return this.http.get(`${url}`)
  }
  fetchAllLogs()
  {
    console.log("called all users");
    const url = "http://localhost:8080/api/auditlogs/getall_logs"
    return this.http.get(`${url}`)
  }
  
  savingUserDetailsAfterLogin(userData:any){
    this.user_details_after_login = userData;
    console.log("user details succefully stored in services")
    console.log(this.user_details_after_login.firstname)
    localStorage.setItem(this.userKey, JSON.stringify(userData));
  }
  editingUsersAfterLogin(userData:any){
    console.log("User data",userData)
    const url ="http://localhost:8080/api/user/updatebyid";
    return this.http.put(`${url}/${userData.userid}`,userData)
  }
  UserRegestrationBYadmin(userData:any){
    const url = "http://localhost:8080/api/user/register";
    return this.http.post(url,userData)
  }
  UpdateUserfromAdmin(userData:any,id:any){
    console.log("UserData from service",userData)
    const url ="http://localhost:8080/api/user/updatebyid";
    return this.http.put(`${url}/${id}`,userData)
  }
  DeleteUserByAdmin(userData:any){
    const url = "http://localhost:8080/api/user/deactivatebyid"
    console.log("delete",userData)
    return this.http.post(url,userData);
  }
  ActivateUserByAdmin(userData:any){
    const url = "http://localhost:8080/api/user/Activatebyid"
    console.log("delete",userData)
    return this.http.post(url,userData);
  }
  PassWordUpdate(password:any){
    const url = "http://localhost:8080/api/user/passwordchange"
    return this.http.put(url,password)
  }
}