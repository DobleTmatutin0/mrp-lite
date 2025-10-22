import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class UrlUtilsService {

    constructor() { }

    /** Codifica cualquier string para que sea seguro en una URL */
    encode(value: string): string {
        return encodeURIComponent(value);
    }
}
