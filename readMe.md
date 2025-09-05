

## framework
![img.png](references/img.png)

# API Swagger
http://localhost:8088/swagger-ui/#/

## DB
docker install mysql
```shell
#启动
docker run -itd --name mysql-test -p 3306:3306 -e MYSQL_ROOT_PASSWORD=123456 mysql
#进入容器
docker exec -it mysql-test bash
#登录mysql
mysql -u root -p
ALTER USER 'root'@'localhost' IDENTIFIED BY '123456';
refer:
https://www.runoob.com/docker/docker-install-mysql.html
```

- https://www.bilibili.com/video/BV1fmvkeeEth/?spm_id_from=333.337.search-card.all.click&vd_source=fdae6f4bfe7a6bb549cf52141d47d2a6
- https://www.youtube.com/watch?v=QuvS_VLbGko


## FE调试 console cmd
1. delete api
```shell
(async function deletePhoto(id){
    await fetch('http://localhost:8088/delete/'+id,{method: "DELETE"})})("5")
```
![img.png](references/img1.png)
2. post api <br/>
发现 只有一个参数有效，filename 值为空
```shell
(async function createPhoto(){
     let photo = {"fileName": "second.jpg"}
     await fetch('http://localhost:8088/create',{
            method: "POST",
            headers: {
                Accept: 'Application/json',
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(photo)
        }).then(result => result.text()).
            then(text => alert(text));
     })();
```
![img.png](references/img2.png)

解决办法：增加注解 @RequestBody

```shell
    @PostMapping("/create")
    public Photo create(@RequestBody Photo photo){
        photo.setId(UUID.randomUUID().toString());
        db.put(photo.getId(), photo);
        return photo;
    }
}
```
![img3.png](references/img3.png)

## builder pattern
https://www.youtube.com/watch?v=MaY_MDdWkQw&list=PLlsmxlJgn1HJpa28yHzkBmUY-Ty71ZUGc&index=5 <br/>

![img4.png](references/img4.png)

![img5.png](references/img5.png)
![img6.png](references/img6.png)

## git 小技巧
在 macOS 或任何其他操作系统上使用 Git 时，提交的身份（即作者和提交者信息）是从 Git 配置中获取的。Git 使用两个配置来确定提交者信息：

`user.name`：这是提交者的名字，它会显示在 Git 提交历史中。
`user.email`：这是提交者的电子邮件地址，它也会显示在 Git 提交历史中。
你可以使用以下命令来查看或设置这些配置：

### 查看当前的配置：
```chatinput
sh
git config --global user.name
git config --global user.email
这些命令会显示全局 Git 配置中设置的名字和电子邮件地址。
```


### 设置或更改配置：
```chatinput
sh
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
这些命令会设置全局的名字和电子邮件地址。全局配置意味着这些信息将用于你机器上所有的 Git 仓库。

```

如果你只想为**当前仓库**设置不同的用户信息，你可以省略 --global 标志：
```chatinput
sh
git config user.name "Your Name"
git config user.email "your.email@example.com"
这样设置的信息只会应用于当前仓库。
如果你在进行 Git 提交时没有明确设置这些信息，Git 会尝试从系统的用户信息或其他配置中推断它们。
如果你的提交信息不正确，你可以在提交后使用 git commit --amend 来修改最后一次提交的信息，或者使用 
git rebase 来修改更早的提交信息。
```


TODO:
1. security 问题
2. UI - vue 学习

Note：
一般很奇怪的问题？ 可能是版本不兼容导致的。


