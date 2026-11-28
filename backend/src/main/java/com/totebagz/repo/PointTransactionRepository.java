package com.totebagz.repo;
import com.totebagz.model.PointTransaction; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface PointTransactionRepository extends JpaRepository<PointTransaction,Long>{List<PointTransaction> findByUserIdOrderByCreatedAtDesc(Long id);}
