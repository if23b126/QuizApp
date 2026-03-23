import { Pipe, PipeTransform } from '@angular/core';
import {User} from '../models/user';

@Pipe({
  name: 'userPipe',
  standalone: true
})
export class UserPipe implements PipeTransform {
  transform(value: { username: string, password: string }): User {
    return {
      userID: null,
      username: value.username,
      password: value.password,
      dateCreated: null,
      dateEdited: null
    }
  }
}
