package baitap_quanlitaisan;

import java.util.ArrayList;

public class AssetManager {
    ArrayList<Asset> list = new ArrayList<>();
    public void addAsset(Asset a) {
        list.add(a);
    }
    public void showValue(Asset a) {
        System.out.println("----------------------");
        a.displayInfo();
    }
    public void report() {
        if (list.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (Asset a : list) {
            showValue(a);
        }
    }
    public void search(String assetCode) {
        boolean found = false;
        for (Asset a : list) {
            if (a.getAssetCode().equalsIgnoreCase(assetCode)) {
                showValue(a);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy tài sản!");
        }
    }
    public void search(double minPrice) {
        boolean found = false;
        for (Asset a : list) {
            if (a.getPurchasePrice() > minPrice) {
                showValue(a);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có tài sản phù hợp!");
        }
    }
    public void updatePrice(String code, double newPrice) {
        boolean found = false;
        for (Asset a : list) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                a.setPurchasePrice(newPrice);
                System.out.println("Cập nhật thành công!");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy mã tài sản!");
        }
    }
}
