# Git_Learn

### Git 初始化

<img src="C:\Users\姚\AppData\Roaming\Typora\typora-user-images\image-20260228152335989.png" alt="image-20260228152335989" style="zoom: 33%;" />

mkdir learn_git 创建git仓库

git init 初始化git仓库

git config --global user.name "yao"

git config --global user.email "3037728760@qq.com"  设置用户名和邮箱

git config --global --list 查看git信息

### Git基本操作

clear 清除屏幕

git log 显示提交日志

git status 查看git状态

*运行 `git rm Git.md`  是告诉 Git “我确认要删除Git.md”*

### Git 操作流程 工作区、暂存区、仓库

<img src="C:\Users\姚\AppData\Roaming\Typora\typora-user-images\image-20260228153250349.png" alt="image-20260228153250349" style="zoom: 25%;" />

git add Git_Learn.md 将目标文件保存到git的暂存区内

git add -A (git add .)将所有文件添加至暂存区内

git commit -m "将暂存区的文件提交到仓库，并添加版本说明"

git rm Git_Learn.md 将文件移除暂存区

### 添加远程仓库

git remote add gitorigin（为远程仓库命名） git@github.com:Chen-9536（用户名）/git-learn.git（远程仓库名）

git remote rename gitorigin origin（重命名）

#### 当路径有中文乱码的情况怎么解决

1.创建纯英文目录 mkdir -p /c/git_ssh_fix/.ssh 

2.生成密钥，强制保存到该目录 (注意 -f 后面的路径) # 如果提示是否覆盖，输入 y ssh-keygen -t ed25519 -C "your_email@example.com" -f /c/git_ssh_fix/.ssh/id_ed25519 -N ""

3.查看公钥

cat /c/git_ssh_fix/.ssh/id_ed25519.pub

4.超级连接

ssh -i /c/git_ssh_fix/.ssh/id_ed25519 

-o UserKnownHostsFile=/c/git_ssh_fix/.ssh/known_hosts

 -o StrictHostKeyChecking=accept-new -T git@github.com

`-i ...`: 明确告诉 SSH：“用这个私钥”，不要去默认目录找。

`-o UserKnownHostsFile=...`: 明确告诉 SSH：“把主机指纹写到这个英文路径的文件里”，**彻底绕过**那个乱码的 `/c/Users/\322\246/` 目录。

`-o StrictHostKeyChecking=accept-new`: 自动信任新主机并写入上面的文件，不再询问 `yes/no`，也不再因为无法写入默认目录而报错。

#### 正常情况

1.生成密钥公钥可以在你指定的文件夹中

ssh-keygen -t ed25519 -C "你的邮箱@example.com"

2.将公钥复制到github上创建ssh公钥

3.测试连接

ssh -T git@github.com

### 推送数据

```
git push -u origin main
```

直接这么推

如果还是路径报错

1、unset HOME

2、git config --global core.sshCommand "ssh -i /c/git_ssh_fix/.ssh/id_ed25519 -o UserKnownHostsFile=/c/git_ssh_fix/.ssh/known_hosts -o StrictHostKeyChecking=accept-new"

3、GIT_SSH_COMMAND="ssh -i /c/git_ssh_fix/.ssh/id_ed25519 -o UserKnownHostsFile=/c/git_ssh_fix/.ssh/known_hosts -o StrictHostKeyChecking=accept-new" git push -u origin master

### 变更再推送