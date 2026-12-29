package com.example.data.repository;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.example.data.local.OtpHistoryDao;
import com.example.data.local.OtpHistoryEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: OtpHistoryRepository.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/example/data/repository/OtpHistoryRepository;", "", "dao", "Lcom/example/data/local/OtpHistoryDao;", "<init>", "(Lcom/example/data/local/OtpHistoryDao;)V", "recentHistory", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/OtpHistoryEntity;", "getRecentHistory", "()Lkotlinx/coroutines/flow/Flow;", "saveOtp", "", "entry", "(Lcom/example/data/local/OtpHistoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class OtpHistoryRepository {
    public static final int $stable = 0;
    private final OtpHistoryDao dao;
    private final Flow<List<OtpHistoryEntity>> recentHistory;

    /* compiled from: OtpHistoryRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.repository.OtpHistoryRepository", f = "OtpHistoryRepository.kt", i = {0, 1}, l = {11, 12}, m = "saveOtp", n = {"entry", "entry"}, nl = {12, 13}, s = {"L$0", "L$0"}, v = 2)
    /* renamed from: com.example.data.repository.OtpHistoryRepository$saveOtp$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OtpHistoryRepository.this.saveOtp(null, this);
        }
    }

    public OtpHistoryRepository(OtpHistoryDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
        this.recentHistory = this.dao.getRecentHistory(20);
    }

    public final Object clearAll(Continuation<? super Unit> continuation) {
        Object objDeleteAll = this.dao.deleteAll(continuation);
        return objDeleteAll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteAll : Unit.INSTANCE;
    }

    public final Object deleteById(long j, Continuation<? super Unit> continuation) {
        Object objDeleteById = this.dao.deleteById(j, continuation);
        return objDeleteById == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteById : Unit.INSTANCE;
    }

    public final Flow<List<OtpHistoryEntity>> getRecentHistory() {
        return this.recentHistory;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveOtp(com.example.data.local.OtpHistoryEntity r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.example.data.repository.OtpHistoryRepository.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.example.data.repository.OtpHistoryRepository$saveOtp$1 r0 = (com.example.data.repository.OtpHistoryRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.repository.OtpHistoryRepository$saveOtp$1 r0 = new com.example.data.repository.OtpHistoryRepository$saveOtp$1
            r0.<init>(r7)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L3e;
                case 1: goto L35;
                case 2: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$0
            r6 = r2
            com.example.data.local.OtpHistoryEntity r6 = (com.example.data.local.OtpHistoryEntity) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto L67
        L35:
            java.lang.Object r3 = r0.L$0
            r6 = r3
            com.example.data.local.OtpHistoryEntity r6 = (com.example.data.local.OtpHistoryEntity) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto L53
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.example.data.local.OtpHistoryDao r3 = r5.dao
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            r4 = 1
            r0.label = r4
            java.lang.Object r3 = r3.insert(r6, r0)
            if (r3 != r2) goto L53
            return r2
        L53:
            com.example.data.local.OtpHistoryDao r3 = r5.dao
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            r4 = 2
            r0.label = r4
            r4 = 20
            java.lang.Object r3 = r3.trimToLimit(r4, r0)
            if (r3 != r2) goto L67
            return r2
        L67:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.OtpHistoryRepository.saveOtp(com.example.data.local.OtpHistoryEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
