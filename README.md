# 📝 Simple Blog System

A lightweight blog application built using **JSP, Servlets, MySQL**, and
a clean **MVC structure**.\
Users can register, log in, add posts, edit posts, delete posts, and
view all posts.

------------------------------------------------------------------------

## ✨ Features

-   🔐 User Registration & Login\
-   📝 Add Blog Posts\
-   ✏️ Edit Blog Posts\
-   ❌ Delete Blog Posts\
-   📄 View All Posts\
-   🗂 MVC Folder Structure\
-   ⚙️ MySQL Database Integration

------------------------------------------------------------------------

## 🛠️ Tech Stack

  Layer          Technology
  -------------- ---------------
  Frontend       JSP, HTML
  Backend        Java Servlets
  Database       MySQL
  Server         Apache Tomcat
  Build Tool     Maven
  Architecture   MVC

------------------------------------------------------------------------

## 📂 Project Structure

    Blog_System/
    │── src/
    │   └── main/
    │       └── java/
    │           └── in/
    │               └── sp/
    │                   ├── controllers/
    │                   │   ├── AddPost.java
    │                   │   ├── AllPost.java
    │                   │   ├── DeletePost.java
    │                   │   ├── EditPost.java
    │                   │   ├── Login.java
    │                   │   ├── Register.java
    │                   │   └── UpdatePost.java
    │                   │
    │                   ├── dbcon/
    │                   │   └── DbConnection.java
    │                   │
    │                   └── models/
    │                       ├── Post.java
    │                       └── User.java
    │
    │── webapp/
    │   ├── META-INF/
    │   ├── WEB-INF/
    │   ├── add_post.jsp
    │   ├── all_post.jsp
    │   ├── dashboard.jsp
    │   ├── editPost.jsp
    │   ├── index.html
    │   ├── login.html
    │   └── register.html
    │
    └── README.md

------------------------------------------------------------------------

## 🗄️ Database Setup

### Create Database

``` sql
CREATE DATABASE simple_blog;
USE simple_blog;
```

### Users Table

``` sql
CREATE TABLE users (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100),
  email VARCHAR(100) UNIQUE,
  password VARCHAR(100)
);
```

### Posts Table

``` sql
CREATE TABLE posts (
  id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT,
  title VARCHAR(255),
  content TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
);
```

------------------------------------------------------------------------

## ⚙️ How to Run the Project

### 1️⃣ Clone the Repository

``` bash
git clone https://github.com/your-username/simple-blog-system.git
```

### 2️⃣ Import Into IDE

-   Open **Eclipse / IntelliJ**\
-   Import as **Maven Project**

### 3️⃣ Configure Database

Update credentials in `DbConnection.java`:

``` java
String url = "jdbc:mysql://localhost:3306/simple_blog";
String username = "root";
String password = "your_password";
```

### 4️⃣ Deploy on Apache Tomcat

-   Run on Server → Tomcat\
-   Build → Clean → Install (Maven)

### 5️⃣ Open in Browser

    http://localhost:8080/Blog_System/

------------------------------------------------------------------------

## 🤝 Contributing

Pull requests are welcome!

------------------------------------------------------------------------

## 📄 License

MIT License
