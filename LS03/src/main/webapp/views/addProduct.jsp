<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
  <title>Thêm sản phẩm</title>
</head>
<body>
<h2>Thêm sản phẩm mới</h2>

<form action="${pageContext.request.contextPath}/add" method="post">
  <table>
    <tr>
      <td>Tên sản phẩm:</td>
      <td><input type="text" name="productName" required></td>
    </tr>
    <tr>
      <td>Giá:</td>
      <td><input type="number" name="price" step="0.01" required></td>
    </tr>
    <tr>
      <td>Mô tả:</td>
      <td><textarea name="description" rows="3" cols="30"></textarea></td>
    </tr>
    <tr>
      <td>Ảnh:</td>
      <td><input type="text" name="image"></td>
    </tr>
    <tr>
      <td colspan="2">
        <button type="submit">Lưu sản phẩm</button>
        <a href="${pageContext.request.contextPath}/"><button type="button">Quay lại danh sách</button></a>
      </td>
    </tr>
  </table>
</form>
</body>
</html>
