package question14;
import java.util.HashMap;
public class PredictiveMaintenanceSystem {
	private HashMap<String, String> equipmentMap;
	
	public HashMap<String, String> getEquipmentMap(){
		return equipmentMap;
	}
	public void setEquipmentMap(HashMap<String, String> equipmentMap) {
		this.equipmentMap = equipmentMap;
	}
	
	public void addEquipment(String equipmentId, String equipmentStatus) {
		equipmentMap.put(equipmentId, equipmentStatus);
	}
	
	public String equipmentMaintenance(String euqipmentId) {
		if (equipmentMap.containsKey(euqipmentId)) {
			String[] arr = equipmentMap.get(euqipmentId).split("-");
			double probability = 0.1 * Double.parseDouble(arr[0]) + 0.2 * Double.parseDouble(arr[1]);
			return "The equipment with ID " + euqipmentId + " has a predicted failure probability of" + probability;
		} else {
			return "Equipment with ID " +euqipmentId +"not found";
		}
	}
	
}
