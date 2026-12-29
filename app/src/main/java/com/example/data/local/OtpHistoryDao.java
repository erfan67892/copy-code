package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: OtpHistoryDao.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H'b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@b\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¢\u0006\u0002\u0010\u000eJ&\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0013J$\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u0018J\u001c\u0010\u001a\u001a\u00020\fH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u001bÊ\u0001\u0002\b\u001e¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/OtpHistoryDao;", "", "getRecentHistory", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/OtpHistoryEntity;", "limit", "", "Landroidx/room/Query;", "value", "SELECT * FROM otp_history ORDER BY timestamp DESC LIMIT :limit", "insert", "", "entry", "(Lcom/example/data/local/OtpHistoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Insert;", "onConflict", "trimToLimit", "keepLimit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DELETE FROM otp_history WHERE id NOT IN (SELECT id FROM otp_history ORDER BY timestamp DESC LIMIT :keepLimit)", "deleteById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DELETE FROM otp_history WHERE id = :id", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DELETE FROM otp_history", "app", "Landroidx/room/Dao;"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes7.dex */
public interface OtpHistoryDao {

    /* compiled from: OtpHistoryDao.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 816)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Flow getRecentHistory$default(OtpHistoryDao otpHistoryDao, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecentHistory");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return otpHistoryDao.getRecentHistory(i);
    }

    static /* synthetic */ Object trimToLimit$default(OtpHistoryDao otpHistoryDao, int i, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trimToLimit");
        }
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return otpHistoryDao.trimToLimit(i, continuation);
    }

    Object deleteAll(Continuation<? super Unit> continuation);

    Object deleteById(long j, Continuation<? super Unit> continuation);

    Flow<List<OtpHistoryEntity>> getRecentHistory(int limit);

    Object insert(OtpHistoryEntity otpHistoryEntity, Continuation<? super Unit> continuation);

    Object trimToLimit(int i, Continuation<? super Unit> continuation);
}
