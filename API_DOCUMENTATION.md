# 企业入职系统API文档

## 用户相关接口

### 1. 根据用户名查询用户信息

**URL**: `GET /user/{username}`

**请求参数**:
- `username` (路径参数): 要查询的用户名

**返回值**:
```json
{
  "code": 200,
  "msg": "success",
  "data": {
    "id": 1,
    "username": "testuser",
    "password": "123456"
  }
}
```

### 2. 用户注册

**URL**: `POST /user/register`

**请求参数**:
```json
{
  "username": "newuser",
  "password": "123456"
}
```

**返回值**:
- 成功:
```json
{
  "code": 200,
  "msg": "注册成功",
  "data": null
}
```
- 用户名已存在:
```json
{
  "code": 500,
  "msg": "用户名已存在",
  "data": null
}
```

### 3. 用户登录

**URL**: `POST /user/login`

**请求参数**:
```json
{
  "username": "testuser",
  "password": "123456"
}
```

**返回值**:
- 成功:
```json
{
  "code": 200,
  "msg": "登录成功",
  "data": null
}
```
- 用户名或密码错误:
```json
{
  "code": 500,
  "msg": "用户名或密码错误",
  "data": null
}
```

## 服务器信息

**基础URL**: `http://localhost:8888`

**数据库配置**:
- 数据库: MySQL
- 地址: localhost:3306
- 数据库名: enterprise_onboarding
- 用户名: root
- 密码: 123456