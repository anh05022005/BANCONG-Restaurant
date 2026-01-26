--DROP table NguoiDung;
--Tao bang NguoiDung
create table NguoiDung(
    ID_ND NUMBER(8,0),
    Email varchar2(50),
    Matkhau varchar2(20),
    Vaitro varchar2(20)
);
---Them rang buoc
alter table NguoiDung
    add constraint ND_Email_NNULL check ('Email' is not null)
    add constraint ND_Matkhau_NNULL check ('Matkhau' is not null)
    add constraint ND_Vaitro_Ten check (Vaitro in ('Nhan Vien','Quan Ly'));
    
---Them khoa chinh
alter table NguoiDung
    add VerifyCode varchar2(10) default null
    add Trangthai varchar2(10) DEFAULT ''
    add constraint NguoiDung_PK PRIMARY KEY (ID_ND);

alter table NguoiDung
    drop column verifycode;
alter table NguoiDung
    drop column trangthai;
    
--Tao bang NhanVien
--drop table NhanVien;
create table NhanVien(
    ID_NV NUMBER(8,0),
    TenNV VARCHAR2(50),
    NgayVL DATE ,
    SDT VARCHAR2(50),
    Chucvu VARCHAR2(50),
    ID_ND NUMBER(8,0) DEFAULT NULL
);
--Them rang buoc cho bang NhanVien
--Them Check Constraint
alter table NhanVien
    add constraint NV_TenNV_NNULL check ('TenNV' is not null)
    add constraint NV_SDT_NNULL check ('SDT' is not null)
    add constraint NV_NgayVL_NNULL check ('NgayVL' is not null)
    add constraint NV_Chucvu_Thuoc check (Chucvu IN ('Phuc vu','Tiep tan','Thu ngan','Bep','Kho','Quan ly'))

--Them khoa chinh
alter table NhanVien
    add constraint NV_PK PRIMARY KEY (ID_NV);

--Them khoa ngoai
ALTER TABLE NhanVien
 ADD CONSTRAINT NV_fk_idND FOREIGN KEY 
 (ID_ND) REFERENCES NguoiDung(ID_ND);
 

--Tao bang MonAn
--drop table MonAn;
create table MonAn(
    ID_MonAn NUMBER(8,0),
    TenMon varchar2(50), 
    DonGia number(8,0),
    Loai varchar2(50)
);
--Them Check Constraint
alter table MonAn
    add constraint MA_TenMon_NNULL check ('TenMon' is not null)
    add constraint MA_DonGia_NNULL check ('Dongia' is not null)
    add constraint MA_Loai_Ten check (Loai in ('Bua sang','Sup','Sa lat','Mon khai vi','Do an nhe','Mon chinh'
                                                 ,'Mon A','Mi ong','Pizzas','Banh mi kep thit','Trang mieng','Set menu'));                                            

--Them khoa chinh
alter table MonAn
    add constraint MonAn_PK PRIMARY KEY (ID_MonAn);
    

--Tao bang Ban
--drop table Ban;
create table Ban(
    ID_Ban NUMBER(8,0),
    TenBan varchar2(50), 
    Vitri varchar2(50)
);
--Them Check Constraint
alter table Ban
    add constraint Ban_TenBan_NNULL check ('TenBan' is not null)
    add constraint Ban_Vitri_NNULL check ('Vitri' is not null);


--Them khoa chinh
alter table Ban
    add constraint Ban_PK PRIMARY KEY (ID_Ban);

drop table TTDatBan
create table TTDatBan(
    ID_Ban number(8,0),
    TenKH varchar2(50),
    SdtKH varchar2(50),
    Ngay date,
    KhungGio varchar2(50),
    TrangThai varchar2(50)
);

alter table TTDatBan
    add constraint TTDatBan_PK PRIMARY KEY (ID_Ban,Ngay,KhungGio);
    
--Them khoa ngoai
ALTER TABLE TTDatBan
    ADD CONSTRAINT TT_fk_idBan FOREIGN KEY 
    (ID_Ban) REFERENCES Ban(ID_Ban)
    add constraint TTDatBan_Ten check (TrangThai in ('Da dat truoc','Con trong'));

alter table TTDatBan
    add constraint Loai_KhungGio check (KhungGio in ('Bua sang','Bua toi'));


--drop table khachhang
create table KhachHang(
    ID_KH NUMBER(8,0),
    TenKH varchar2(50), 
    Ngaythamgia date, 
    SdtKH varchar2(50)
);
--Them Check Constraint
alter table KhachHang
    add constraint KH_TenKH_NNULL check ('TenKH' is not null)
    add constraint KH_Ngaythamgia_NNULL check ('Ngaythamgia' is not null)
    add constraint KH_SdtKH_NNULL check ('SdtKH' is not null);

---Them khoa chinh
alter table KhachHang
    add constraint KhachHang_PK PRIMARY KEY (ID_KH);
    

--drop table HoaDon
create table HoaDon(
    ID_HoaDon NUMBER(8,0),
    ID_KH varchar2(50),
    ID_Ban number(8,0),
    NgayHD date,
    Tongtien number(10,0)
);

--Them Check Constraint
alter table HoaDon
    add constraint HD_NgayHD_NNULL check ('NgayHD' is not null);

--Them khoa chinh
alter table HoaDon
    add constraint HD_PK PRIMARY KEY (ID_HoaDon);

alter table HoaDon
    add tenKH varchar2(50);

alter table HoaDon
    add sdtKH varchar2(50);

alter table HoaDon
    add Khunggio varchar2(50);
alter table HoaDon
    drop column KHUNGGIO;
    
ALTER TABLE HoaDon
 ADD CONSTRAINT HD_fk_idBan FOREIGN KEY 
 (ID_Ban) REFERENCES Ban(ID_Ban);
 
 --Tao bang CTHD
--drop table CTHD;
create table CTHD(
    ID_HoaDon NUMBER(8,0),
    ID_MonAn number(8,0),
    SoLuong number(3,0),
    Thanhtien number(10,0)
);

--Them Check Constraint
alter table CTHD
    add constraint CTHD_SoLuong_NNULL check ('SoLuong' is not null);

--Them khoa chinh
alter table CTHD
    add constraint CTHD_PK PRIMARY KEY (ID_HoaDon,ID_MonAn);

ALTER TABLE CTHD
 ADD CONSTRAINT CTHD_fk_idHD FOREIGN KEY 
 (ID_HoaDon) REFERENCES HoaDon(ID_HoaDon)
 ADD CONSTRAINT CTHD_fk_idMonAn FOREIGN KEY 
 (ID_MonAn) REFERENCES MonAn(ID_MonAn);
 
 
 ---tao trigger
 
 --  Trigger Thanh tien o CTHD bang SoLuong x Dongia cua mon an do

CREATE OR REPLACE TRIGGER Tg_CTHD_Thanhtien
BEFORE INSERT OR UPDATE OF SoLuong ON CTHD
FOR EACH ROW
DECLARE 
    gia MonAn.DonGia%TYPE;
BEGIN
    SELECT DonGia
    INTO gia
    FROM MonAn
    WHERE MonAn.ID_MonAn = :new.ID_MonAn;
    
    :new.ThanhTien := :new.SoLuong * gia;
END;
/

--- Trigger Tien mon an o Hoa Don bang tong thanh tien o CTHD
CREATE OR REPLACE TRIGGER Tg_HD_Tongtien
AFTER INSERT OR UPDATE OR DELETE ON CTHD
FOR EACH ROW
BEGIN
    IF INSERTING THEN    
        UPDATE HoaDon SET Tongtien = Tongtien + :new.ThanhTien WHERE HoaDon.ID_HoaDon=:new.ID_HoaDon;
    END IF;
    
    IF UPDATING THEN    
        UPDATE HoaDon SET Tongtien = Tongtien + :new.ThanhTien - :old.ThanhTien WHERE HoaDon.ID_HoaDon=:new.ID_HoaDon;
    END IF;
    
    IF DELETING THEN    
        UPDATE HoaDon SET Tongtien = Tongtien - :old.ThanhTien WHERE HoaDon.ID_HoaDon=:old.ID_HoaDon;
    END IF;
END;

--Procudure them mot nhan vien moi voi cac thong tin tenNV, NgayVL, SDT, Chucvu, ID_NQL, Tinhtrang
CREATE OR REPLACE PROCEDURE NV_ThemNV(tenNV NHANVIEN.TenNV%TYPE, NgayVL NHANVIEN.NgayVL%TYPE, SDT NHANVIEN.SDT%TYPE,
Chucvu NHANVIEN.Chucvu%TYPE)
IS
    v_ID_NV NHANVIEN.ID_NV%TYPE;

BEGIN
    --Them ma KH tiep theo
    SELECT MIN(ID_NV)+1
    INTO v_ID_NV
    FROM NHANVIEN
    WHERE ID_NV + 1 NOT IN(SELECT ID_NV FROM NHANVIEN);
    
    INSERT INTO NhanVien(ID_NV,TenNV,NgayVL,SDT,Chucvu) 
    VALUES (v_ID_NV,tenNV,TO_DATE(NgayVL,'dd-MM-YYYY'),SDT,Chucvu);
    EXCEPTION WHEN NO_DATA_FOUND THEN
        RAISE_APPLICATION_ERROR(-20001,'Thong tin khong hop le');
END NV_ThemNV;
/


-- Procedure xem thong tin NHANVIEN voi thong tin idNV
CREATE OR REPLACE PROCEDURE NV_XemTT(idNV NHANVIEN.ID_NV%TYPE)
IS
    v_count NUMBER := 0;
BEGIN 
    FOR cur IN (SELECT TenNV, NgayVL, SDT, Chucvu -- Kiểm tra lại tên cột
                FROM NHANVIEN
                WHERE ID_NV = idNV)
    LOOP
        v_count := v_count + 1;
        DBMS_OUTPUT.PUT_LINE('Ma nhan vien: ' || idNV);
        DBMS_OUTPUT.PUT_LINE('Ten nhan vien: ' || cur.TenNV);
        DBMS_OUTPUT.PUT_LINE('Ngay vao lam: ' || TO_CHAR(cur.NgayVL, 'dd-MM-YYYY'));
        DBMS_OUTPUT.PUT_LINE('Chuc vu: ' || cur.Chucvu);
    END LOOP;

    IF v_count = 0 THEN
        RAISE_APPLICATION_ERROR(-20000, 'Nhan vien khong ton tai');
    END IF;
END NV_XemTT;
/

-- Procedure liet ke danh sach hoa don tu ngay A den ngay B
CREATE OR REPLACE PROCEDURE DS_HoaDon_tuAdenB(fromA DATE, toB DATE)
IS
BEGIN 
    FOR cur IN (SELECT ID_HOADON,ID_KH,ID_BAN,NGAYHD,TIENMONAN,TIENGIAM,TONGTIEN,TRANGTHAI   
    FROM HOADON WHERE NGAYHD BETWEEN fromA AND (toB +1);
    )
    LOOP
        DBMS_OUTPUT.PUT_LINE('Ma hoa don: '||cur.ID_HOADON);
        DBMS_OUTPUT.PUT_LINE('Ma khach hang: '||cur.ID_KH);
        DBMS_OUTPUT.PUT_LINE('Ma ban: '||cur.ID_BAN);
        DBMS_OUTPUT.PUT_LINE('Ngay hoa don: '||TO_CHAR(cur.NgayHD,'dd-MM-YYYY');
        DBMS_OUTPUT.PUT_LINE('Tien mon an: '||cur.TIENMONAN);
        DBMS_OUTPUT.PUT_LINE('Tien giam: '||cur.TIENGIAM);
        DBMS_OUTPUT.PUT_LINE('Tong tien: '||cur.TONGTIEN);
        DBMS_OUTPUT.PUT_LINE('Trang thai: '||cur.TRANGTHAI);
        
        EXCEPTION WHEN NO_DATA_FOUND THEN
             RAISE_APPLICATION_ERROR(-20000,'Khong co hoa don nao');
    END LOOP;
END;

ALTER SESSION SET NLS_DATE_FORMAT = 'dd-MM-YYYY';

--them data nguoidung
INSERT INTO NguoiDung(ID_ND,Email,MatKhau,Trangthai,Vaitro) VALUES (100,'HoangBao@gmail.com','123','Verified','Nhan Vien');
INSERT INTO NguoiDung(ID_ND,Email,MatKhau,Trangthai,Vaitro) VALUES (101,'DoAnh@gmail.com','123','Verified','Nhan Vien');


--them data nhan vien
INSERT INTO NhanVien(ID_NV,TenNV,NgayVL,SDT,Chucvu,ID_ND) VALUES (100,'Hoang Gia Bao','26/03/2023','0848044725','Nhan Vien',100);
INSERT INTO NhanVien(ID_NV,TenNV,NgayVL,SDT,Chucvu,ID_ND) VALUES (101,'Do Thi Ngoc Anh','26/03/2023','0838033334','Tiep tan',101);

--them data monan

--bua sang
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(1,'BANCONGS BREAKFAST', 159000,'Bua sang');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(2,'BUA SANG KIEU ANH', 149000,'Bua sang');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(3,'BANH MI TRUNG TRAN',149000,'Bua sang');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(4,'BANH SUNG BO TRUYEN THONG', 55000,'Bua sang');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(5,'BANH SUNG BO CHOCOLATE', 250000,'Bua sang');


--sup
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(6,'SUP BI DO', 89000,'Sup');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(7,'SUP MANG TAY SO DIEP', 99000,'Sup');

--sa lat

insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(8,'SA LAT GA NUONG', 169000,'Sa lat');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(9,'SA LAT DAC BIET BANCONG', 169000,'Sa lat');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(10,'SA LAT HY LAP',149000,'Sa lat');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(11,'SA LAT RAU CU NUONG VA LUON VIT XONG KHOI', 169000,'Sa lat');

--mon khai vi
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(12,'DO NGUOI TONG HOP', 380000,'Mon khai vi');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(13,'BRUSCHETTA', 95000,'Mon khai vi');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(14,'BANH MI BO TOI',95000,'Mon khai vi');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(15,'OT CHUONG BO LO PHOMAI', 145000,'Mon khai vi');


--do an nhe
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(16,'KHOAI TAY CHIEN', 89000,'Do an nhe');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(17,'KHOAI CHIEN BANCONG', 99000,'Do an nhe');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(18,'NACHOS CHAY',155000,'Do an nhe');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(19,'NACHOS BO PHU PHOMAI', 165000,'Do an nhe');


--mon chinh
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(20,'BIT TET NAC LUNG', 295000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(21,'SUON CUU BO LO', 399000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(22,'DUI GA NUONG',195000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(23,'CA HOI AP CHAO SOT CHANH LEO', 295000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(24,'CA VUOC AP CHAO SOT BO CHANH', 285000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(25,'DUI VIT NAU CHAM KIEU PHAP', 289000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(26,'SUON HEO NUONG BBQ',289000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(27,'SET BBQ FAMILY (4-5 PAX)', 899000,'Mon chinh');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(28,'BIT TET THAN BO DUNG KEM FOAM KHOAI TAY', 355000,'Mon chinh');

--mon a
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(29,'BUN CHA', 120000,'Mon A');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(30,'MI XAO TRUYEN THONG', 120000,'Mon A');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(31,'PHO XAO',120000,'Mon A');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(32,'NEM CUON TOM', 120000,'Mon A');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(33,'NEM RAN', 115000,'Mon A');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(34,'COM TAM SAI GON', 120000,'Mon A');

--my ong
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(35,'MY Y THIT BO BAM', 155000,'Mi ong');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(36,'MY Y SOT KEM PHOMAI VA THIT HUN KHOI', 159000,'Mi ong');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(37,'MY Y CA HOI SOT KEM NAM',159000,'Mi ong');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(38,'MY Y GA KEM NAM', 159000,'Mi ong');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(39,'MY Y PESTO', 139000,'Mi ong');


--pizza
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(40,'PIZZA SALAMI', 159000,'Pizzas');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(41,'PIZZA GA CAY', 159000,'Pizzas');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(42,'PIZZA HAI SAN',165000,'Pizzas');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(43,'PIZZA CHAY', 135000,'Pizzas');


--banh mi kep thit
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(44,'BANCONG BURGER', 185000,'Banh mi kep thit');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(45,'CHICKEN BURGER', 169000,'Banh mi kep thit');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(46,'VEGETABLE BURGER',159000,'Banh mi kep thit');


--trang mieng
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(47,'TIRAMISU', 75000,'Trang mieng');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(48,'CHOCOLATE MOUSSE', 75000,'Trang mieng');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(49,'DAU PHO MAI',75000,'Trang mieng');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(50,'SEN DUA', 85000,'Trang mieng');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(51,'MATCHA BUOI', 85000,'Trang mieng');

--set menu
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(52,'SET 2 NGUOI- 01', 779000,'Set menu');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(53,'SET 2 NGUOI- 02',869000,'Set menu');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(54,'SET GIA DINH 01', 1429000,'Set menu');
insert into MonAn(ID_MonAn,TenMon,Dongia,Loai) values(55,'SET GIA DINH 02', 1719000,'Set menu');


-- Thêm dữ liệu vào bảng Ban

-- Tầng 1
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (100, 'Ban T1.1', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (101, 'Ban T1.2', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (102, 'Ban T1.3', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (103, 'Ban T1.4', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (104, 'Ban T1.5', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (105, 'Ban T1.6', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (106, 'Ban T1.7', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (107, 'Ban T1.8', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (108, 'Ban T1.9', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (109, 'Ban T1.10', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (110, 'Ban T1.11', 'Tang 1');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (111, 'Ban T1.12', 'Tang 1');

-- Tầng 2
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (112, 'Ban T2.1', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (113, 'Ban T2.2', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (114, 'Ban T2.3', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (115, 'Ban T2.4', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (116, 'Ban T2.5', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (117, 'Ban T2.6', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (118, 'Ban T2.7', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (119, 'Ban T2.8', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (120, 'Ban T2.9', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (121, 'Ban T2.10', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (122, 'Ban T2.11', 'Tang 2');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (123, 'Ban T2.12', 'Tang 2');

-- Tầng 3 
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (124, 'Ban T3.1', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (125, 'Ban T3.2', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (126, 'Ban T3.3', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (127, 'Ban T3.4', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (128, 'Ban T3.5', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (129, 'Ban T3.6', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (130, 'Ban T3.7', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (131, 'Ban T3.8', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (132, 'Ban T3.9', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (133, 'Ban T3.10', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (134, 'Ban T3.11', 'Tang 3');
INSERT INTO Ban(ID_Ban, TenBan, Vitri) VALUES (135, 'Ban T3.12', 'Tang 3');