package question15;
import java.util.*;

public class ParcelServiceSystem {
	private HashMap<String, String> securePackageMap;
	
	public HashMap<String, String> getSecurePackageMap(){
		return securePackageMap;
	}
	public void setSecurePackageMap(HashMap<String, String> securePackageMap) {
		this.securePackageMap = securePackageMap;
	}
	
	public void registerParcel(String secureCode, String deliveryStatus) {
		securePackageMap.put(secureCode, deliveryStatus);
	}

	public String checkDeliveryStatus(String secureCode) {
		if (securePackageMap.containsKey(secureCode)) {
			return "The delivery status is In  " + securePackageMap.get(secureCode) 
			+ " for the secure code " + secureCode;
		}else {
			return "The secure code "+secureCode + " does not Exist";
		}
	}

}
