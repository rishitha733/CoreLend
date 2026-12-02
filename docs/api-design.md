# &#x20;                    **Customer APIs**

* Create Customer

POST /api/customers



Request:



{

&#x20; "customerName": "Basava Rishitha",

&#x20; "email": "rishitha@gmail.com",

&#x20; "phone": "9876543210",

&#x20; "pan": "ABCDE1234F"

}

Response:



{

&#x20; "id": 1,

&#x20; "message": "Customer Created Successfully"

}

* Get Customer By Id

GET /api/customers/1



Response:



{

&#x20; "id": 1,

&#x20; "customerName": "Basava Rishitha",

&#x20; "email": "rishitha@gmail.com",

&#x20; "phone": "9876543210",

&#x20; "pan": "ABCDE1234F"

}

* Get All Customers

GET /api/customers



* Update Customer

PUT /api/customers/1

