Có 2 lỗi chính trong ShippingFeeCalculator.

1. Lỗi tính phí cân nặng với số lẻ

Quy tắc nghiệp vụ:

1kg đầu tiên: 50.000
Mỗi kg tiếp theo (hoặc phân số của kg) : +10.000

Điều này có nghĩa là:

1.1kg → tính thêm 1kg
1.5kg → tính thêm 1kg
2.3kg → tính thêm 2kg

=> Phải dùng làm tròn lên (Math.ceil)

Code hiện tại:

weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);

Math.floor() làm tròn xuống.

Ví dụ:

Trường hợp 1: 1.5kg
Math.floor(1.5 - 1)
= Math.floor(0.5)
= 0

Kết quả:

50000 + 0 = 50000

❌ Sai

Đúng phải là:

50000 + 10000 = 60000
Trường hợp 2: 2.3kg
Math.floor(2.3 - 1)
= Math.floor(1.3)
= 1

Kết quả:

50000 + 10000 = 60000

❌ Sai

Đúng phải là:

50000 + 20000 = 70000
2. Lỗi tính phí khoảng cách ở ngưỡng biên

Quy tắc:

< 10km → 0
10km → <50km → 5.000/km
>= 50km → 4.000/km

Code hiện tại:

if (distanceKm < 10) {
distanceFee = 0;
} else if (distanceKm < 50) {
distanceFee = distanceKm * 5000;
} else {
distanceFee = distanceKm * 4000;
}

Logic này đúng về mặt điều kiện biên, nhưng cần kiểm thử kỹ:

10km → vào nhánh 5000 ✅
49km → vào nhánh 5000 ✅
50km → vào nhánh 4000 ✅

Nếu khách phản ánh sai ở 49/50km thì nguyên nhân thường là thiếu test boundary, dễ sửa nhầm sau này.