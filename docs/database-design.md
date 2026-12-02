# &#x09;							**Database Design**

### &#x09;		**Customer**

&#x09;						Column	Type

&#x09;						id	BIGINT

&#x09;					customer\_name	VARCHAR(100)

&#x09;						email	VARCHAR(100)

&#x09;						phone	VARCHAR(20)

&#x09;						pan	VARCHAR(20)

### &#x09;		**Loan**

&#x09;						Column	Type

&#x09;						id	BIGINT

&#x09;						customer\_id	BIGINT

&#x09;						amount	DECIMAL

&#x09;						status	VARCHAR(30)

### &#x09;		**Payment**

&#x09;						Column	Type

&#x09;						id	BIGINT

&#x09;						loan\_id	BIGINT

&#x09;						amount	DECIMAL

&#x09;						payment\_date	DATE

