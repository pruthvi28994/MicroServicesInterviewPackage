import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class UserDataServiceService {

  userDetailsServiceHost : string = 'http://localhost:8080/user-details';

  constructor(private http: HttpClient) { }

  public getUserData(){
    return this.http.get('https://jsonplaceholder.typicode.com/users');
  }

  public loginUser(data:any){
    return this.http.put(this.userDetailsServiceHost + '/v1/login',data);
  }

  public registerUser(data:any){
    return this.http.put(this.userDetailsServiceHost + '/v1/register-user',data);
  }
}
