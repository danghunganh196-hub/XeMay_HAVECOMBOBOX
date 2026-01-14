<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 12/1/2025
  Time: 12:21 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>DSXEMAY</title>
</head>
<style>
    form{
        background: bisque;
        color: saddlebrown;
    }
    body{
        background:bisque;
    }
    table{
        border: 2px solid saddlebrown;
        padding: 5px;
    }
</style>
<h1>Form sua thong tin</h1><br>
<form action="/update" method="post">
    <label>id</label>
    <input name = "id" type="number" value="${x_detail.id}" hidden><br>

    <label>Biển số</label>
    <input type="text" name = "bienso" value="${x_detail.bienso}"><br>

    <label>Hãng xe</label>
    <select name="hangxe" >
        <option value="${x_detail.hangxe}">CHON DI</option>
        <option value="${x_detail.hangxe}">BMW</option>
        <option value="${x_detail.hangxe}">TOYOTA</option>
        <option value="${x_detail.hangxe}">MERCEDES</option>
        <option value="${x_detail.hangxe}">HYUNDAI</option>
    </select>
    <br>

    <label>Tình trạng</label>
    <input type="radio" name="tinhtrang" value="true" ${x_detail.tinhtrang? "checked" : ""}>Còn hàng
    <input type="radio" name="tinhtrang" value="false" ${!x_detail.tinhtrang? "checked" : ""}>Hết hàng<br>

    <label>Ngày nhập</label>
    <input type="date" name ="ngaynhap" value="${x_detail.ngaynhap}"><br>

    <label>Giá xe</label>
    <input type="number" name="giatien" value="${x_detail.giatien}"><br>

    <button formaction="/update">Update</button>
</form>
<hr>
<a href="/read"><button>LOAD DU LIEU</button></a>
<body>
    <table border="1" style="border-collapse: collapse">
        <thead>
            <td>id</td>
            <td>bienso</td>
            <td>hang xe</td>
            <td>gia xe</td>
            <td>tinh trang</td>
            <td>ngaynhap</td>
            <td>Action</td>
        </thead>
        <tbody>
            <c:forEach items="${dsxm}" var = "xm" varStatus="i">
                <tr>
                <td>${xm.id}</td>
                <td>${xm.bienso}</td>
                <td>${xm.hangxe}</td>
                <td>${xm.giatien}</td>
                <td>${xm.tinhtrang?"Còn hàng" : "Hết hàng"}</td>
                <td>${xm.ngaynhap}</td>
                <td><a href="/detail?id=${xm.id}"><button>Detail</button></a></td>
                    <td><button type="button" onclick="xoa('${xm.id}')">Delete</button></td>
                </tr>
                <script>
                    function xoa(id){
                        cf = confirm("Chắc chắn xoá xe này??");
                        if(cf){
                            location.href = "/delete?id=" +id;
                        }
                    }
                </script>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
