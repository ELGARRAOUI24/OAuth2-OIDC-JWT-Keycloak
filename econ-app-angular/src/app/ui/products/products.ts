import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';

@Component({
  selector: 'app-products',
  standalone: false,
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products implements OnInit{
  products : any;
  constructor(private http : HttpClient) {
  }

  ngOnInit() {
    this.http.get("http://localhost:8091/api/products").subscribe({
      next : resp => {
        this.products=resp;
      },
      error : err => {
        console.log(err);
      }
    })
  }
}
