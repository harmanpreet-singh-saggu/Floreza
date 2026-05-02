setTimeout(() => {
    const box = document.getElementById('messagebox');
    box.style.display = 'none';
}, 2000);

var productid;
function addtowishlist(id)
{
//                const heart = document.getElementById('heart');
//                heart.classList.toggle('red');

    productid = id;
    console.log(id);
    console.log("add to wishlist");
    var url = "/user/addtowishlist?productid=" + id;

    fetch(url)
            .then(response => response.text())
            .then(ans => renderAsHtml(ans));
}
function renderAsHtml(ans)
{
    console.log(ans);

    if (ans.match("Already"))
    {
        swal({
            title: "Error!",
            text: "Already in Wishlist",
            icon: "warning",
            button: "OK"
        });
    } else if (ans.match("Added"))
    {
        swal({
            title: "Success!!",
            text: "Add to your Wishlist",
            icon: "success",
            button: "OK"
        })
                .then((value) => {
                    location.reload();
                });
        var heart1 = document.getElementById("heart1");

        heart1.classList.remove("fa", "fa-heart-o", "fa-lg", "text-dark");
        heart1.classList.add("fa", "fa-heart", "fa-lg", "text-danger");
    } else
    {
        var url = "/productdetails/" + productid;
        location.replace("http://localhost:8080/userlogin?returnUrl=" + url);
    }
}


function removefromwishlist(id)
{
//                const heart = document.getElementById('heart');
//                heart.classList.toggle('red');

    console.log("remove from wishlist");
    console.log(id);
    var url = "/user/removefromwishlist?productid=" + id;

    fetch(url)
            .then(response => response.text())
            .then(ans => renderAsHtml2(ans));
}
function renderAsHtml2(ans)
{
    console.log(ans);

    if (ans.match("Notremoved"))
    {
        swal({
            title: "Error!",
            text: "Already in Wishlist",
            icon: "warning",
            button: "OK"
        });
    } else if (ans.match("Removed"))
    {
        swal({
            title: "Success!!",
            text: "Removed from your Wishlist",
            icon: "success",
            button: "OK"
        })
                .then((value) => {
                    location.reload();
                });
        var heart2 = document.getElementById("heart2");
        heart2.classList.add("fa", "fa-heart-o", "fa-lg", "text-dark");
    } else
    {
        window.open("http://localhost:8080/userlogin", "_top");
    }
}

function add()
{
    document.getElementById("fname").readOnly = true;
    document.getElementById("lname").readOnly = true;
    document.getElementById("email").readOnly = true;
    document.getElementById("phone").readOnly = true;
}

function remove()
{
    document.getElementById("fname").readOnly = false;
    document.getElementById("lname").readOnly = false;
    document.getElementById("phone").readOnly = false;
    document.getElementById("savebutton").style.visibility = 'visible';
}

var counterquantity = 1;
function lessQuantity(iterator, id)
{
    var count = document.getElementById(iterator).value;
    if (count > 1)
    {
        quantity = count - 1;
        document.getElementById(iterator).value = quantity;
    }

    var formdata = new FormData();
    formdata.append("cartid", id);
    formdata.append("quantity", quantity);

    var url = "./increaseDecreaseQuantity";

    fetch(url, {method: "POST", body: formdata})
            .then(response => response.text())
            .then(ans => renderAsHtml4(ans));
}
function renderAsHtml4(ans)
{
    console.log(ans);
    if (ans.match("Updated"))
    {
        location.reload();
    }
}

function moreQuantity(iterator, id)
{
    var quantity = document.getElementById(iterator).value;
    count = parseInt(quantity);
    quantity = count + 1;
    document.getElementById(iterator).value = quantity;

    var formdata = new FormData();
    formdata.append("cartid", id);
    formdata.append("quantity", quantity);

    var url = "./increaseDecreaseQuantity";

    fetch(url, {method: "POST", body: formdata})
            .then(response => response.text())
            .then(ans => renderAsHtml3(ans));
}
function renderAsHtml3(ans)
{
    console.log(ans);
    if (ans.match("Updated"))
    {
        location.reload();
    }
}

var counter = 1;
function less()
{
    if (counter > 1)
    {
        counter = counter - 1;
        document.getElementById("quantity").value = counter;
    }
}

function more()
{
    counter = counter + 1;
    document.getElementById("quantity").value = counter;
}


function purchase(address,city,country)
{
    var formdata = new FormData();
    formdata.append("address", address);
    formdata.append("city", city);
    formdata.append("country", country);

    var url = "./purchasedProducts";

    fetch(url, {method: "POST", body: formdata})
            .then(response => response.text())
            .then(ans => renderAsHtml5(ans));
}
function renderAsHtml5(ans)
{
    console.log(ans);
    if (ans.match("success"))
    {
//        window.open("http://localhost:8080/user/userorders", "_blank");
        location.reload();
    }
}

function paymentlogic()
{
    var pin = document.getElementById("pincode").value;
    var address = document.getElementById("address").value;
    var city = document.getElementById("city").value;
    var country = document.getElementById("country").value;

    if (pin === "")
    {
        swal({
            title: "Warning",
            text: "Please Enter Your Area Pincode",
            icon: "warning",
            button: "OK"
        });
    } else if (address === "")
    {
        swal({
            title: "Warning",
            text: "Please Enter Your Delivery Address",
            icon: "warning",
            button: "OK"
        });
    } else if (city === "")
    {
        swal({
            title: "Warning",
            text: "Please Enter Your City",
            icon: "warning",
            button: "OK"
        });
    } else if (country === "")
    {
        swal({
            title: "Warning",
            text: "Please Enter Your Country",
            icon: "warning",
            button: "OK"
        });
    } else
    {
        var totalprice = parseInt(document.getElementById("totalprice").innerHTML);
        var options = {
            "key": "rzp_test_96HeaVmgRvbrfT",
            "amount": totalprice + "00",
            "name": "FLOREZA",
            "description": "",
            "image": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQOmghn1er2yRA0yXfMRmroSSpWEdAGNV5KHg&usqp=CAU",
            "handler": function (response) {

                if (response.razorpay_payment_id == "" || response.razorpay_payment_id == undefined) {

                    window.location.href = "payment_action?status=failed";
                    // paymentfail(authormobile,"Payment failed!");

                    alert("Payment Failed");

                } else {
                    purchase(address,city,country);


                    //success
                    //payment success
                    //call your book payment function here
                }
            },
            "prefill": {
                "name": "",
                "email": ""
            },
            "notes": {
                "address": ""
            },
            "theme": {
                "color": "#F37254"
            },
            "modal": {
                "ondismiss": function () {
                    $("#statusmodal").modal("show");
                    document.getElementById("status").innerHTML = "Payment failed ! Try again";
                }
            }
        };



        var rzp1 = new Razorpay(options);
        rzp1.on('payment.failed', function (response) {
            console.log("a2");
            console.log(response.error.code);

            alert("Payment Failed");


            // paymentfail(authormobile,"Payment failed!");
            // rzp1.close();
            // alert(response.error.code);
            // alert(response.error.description);
            // alert(response.error.source);
            // alert(response.error.step);
            // alert(response.error.reason);
            // alert(response.error.metadata.order_id);
            // alert(response.error.metadata.payment_id);

        });
        rzp1.open();
    }


}

function pincode()
{
    var pincode = document.getElementById("pincode").value;

    var formdata = new FormData();
    formdata.append("pincode", pincode);

    var url = "./pincodecharges";

    fetch(url, {method: "POST", body: formdata})
            .then(response => response.text())
            .then(ans => renderAsHtml6(ans));

    console.log(pincode);
}

function renderAsHtml6(ans)
{
    console.log(ans);
    var charges = parseInt(ans);

    if (charges !== 0)
    {
        var price = parseInt(document.getElementById("itemprice").innerHTML);
        var newprice = price + charges;
        document.getElementById("shipcharge").style.display = '';
        document.getElementById("charges").innerHTML = "Rs " + charges;
        document.getElementById("totalprice").innerHTML = newprice;
    }
}

function search()
{

    console.log("hello");
    var productsearch = document.getElementById("search").value;

    var formdata = new FormData();
    formdata.append("productsearch", productsearch);

    var url = "../searchproduct";

    fetch(url, {method: "POST", body: formdata})
            .then(response => response.text())
            .then(ans => renderAsHtml7(ans));
}

function renderAsHtml7(ans)
{
    console.log(ans);
    var obj = JSON.parse(ans);
    console.log(obj);


    var output = '';
    for (let i = 0; i < obj.length; i++) {
        output += `<option data-value="` + obj[i].productID + `" value="` + obj[i].details + `"></option>`;
    }
    document.getElementById("names").innerHTML = output;

}

function product()
{
    var value = document.getElementById("search").value;
    var value2send = document.querySelector("#names option[value='" + value + "']").dataset.value;
    window.open("http://localhost:8080/productdetails/" + value2send, "_self");
    console.log(value2send);
}