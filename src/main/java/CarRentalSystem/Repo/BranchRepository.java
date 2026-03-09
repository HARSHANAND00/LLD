package CarRentalSystem.Repo;

import CarRentalSystem.Model.Branch;
import lombok.Getter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Getter
public class BranchRepository {

    private final ConcurrentMap<String, Branch> branches = new ConcurrentHashMap<>();

    public void addBranch(Branch branch) {
        branches.put(branch.getBranchId(), branch);
    }

    public Branch getBranchById(String branchId) {
        return branches.get(branchId);
    }

    // Optional helper for cleaner code if using getBranch()
    public Branch getBranch(String branchId) {
        return branches.get(branchId);
    }
}
