package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtpHistoryEntity.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\nHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0007\u0010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\b(-Ê\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/example/data/local/OtpHistoryEntity;", "", "id", "", "normalizedCode", "", "originalCode", "serviceName", "categoryLabel", "confidence", "", "messagePreview", "timestamp", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V", "getId", "()J", "Landroidx/room/PrimaryKey;", "autoGenerate", "getNormalizedCode", "()Ljava/lang/String;", "getOriginalCode", "getServiceName", "getCategoryLabel", "getConfidence", "()I", "getMessagePreview", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/room/Entity;", "tableName", "otp_history", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes7.dex */
public final /* data */ class OtpHistoryEntity {
    public static final int $stable = 0;
    private final String categoryLabel;
    private final int confidence;
    private final long id;
    private final String messagePreview;
    private final String normalizedCode;
    private final String originalCode;
    private final String serviceName;
    private final long timestamp;

    public OtpHistoryEntity(long j, String normalizedCode, String originalCode, String serviceName, String categoryLabel, int i, String messagePreview, long j2) {
        Intrinsics.checkNotNullParameter(normalizedCode, "normalizedCode");
        Intrinsics.checkNotNullParameter(originalCode, "originalCode");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
        Intrinsics.checkNotNullParameter(messagePreview, "messagePreview");
        this.id = j;
        this.normalizedCode = normalizedCode;
        this.originalCode = originalCode;
        this.serviceName = serviceName;
        this.categoryLabel = categoryLabel;
        this.confidence = i;
        this.messagePreview = messagePreview;
        this.timestamp = j2;
    }

    public /* synthetic */ OtpHistoryEntity(long j, String str, String str2, String str3, String str4, int i, String str5, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, str, str2, str3, str4, i, str5, (i2 & 128) != 0 ? System.currentTimeMillis() : j2);
    }

    public static /* synthetic */ OtpHistoryEntity copy$default(OtpHistoryEntity otpHistoryEntity, long j, String str, String str2, String str3, String str4, int i, String str5, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = otpHistoryEntity.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            str = otpHistoryEntity.normalizedCode;
        }
        return otpHistoryEntity.copy(j3, str, (i2 & 4) != 0 ? otpHistoryEntity.originalCode : str2, (i2 & 8) != 0 ? otpHistoryEntity.serviceName : str3, (i2 & 16) != 0 ? otpHistoryEntity.categoryLabel : str4, (i2 & 32) != 0 ? otpHistoryEntity.confidence : i, (i2 & 64) != 0 ? otpHistoryEntity.messagePreview : str5, (i2 & 128) != 0 ? otpHistoryEntity.timestamp : j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNormalizedCode() {
        return this.normalizedCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOriginalCode() {
        return this.originalCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCategoryLabel() {
        return this.categoryLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final int getConfidence() {
        return this.confidence;
    }

    /* renamed from: component7, reason: from getter */
    public final String getMessagePreview() {
        return this.messagePreview;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final OtpHistoryEntity copy(long id, String normalizedCode, String originalCode, String serviceName, String categoryLabel, int confidence, String messagePreview, long timestamp) {
        Intrinsics.checkNotNullParameter(normalizedCode, "normalizedCode");
        Intrinsics.checkNotNullParameter(originalCode, "originalCode");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
        Intrinsics.checkNotNullParameter(messagePreview, "messagePreview");
        return new OtpHistoryEntity(id, normalizedCode, originalCode, serviceName, categoryLabel, confidence, messagePreview, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtpHistoryEntity)) {
            return false;
        }
        OtpHistoryEntity otpHistoryEntity = (OtpHistoryEntity) other;
        return this.id == otpHistoryEntity.id && Intrinsics.areEqual(this.normalizedCode, otpHistoryEntity.normalizedCode) && Intrinsics.areEqual(this.originalCode, otpHistoryEntity.originalCode) && Intrinsics.areEqual(this.serviceName, otpHistoryEntity.serviceName) && Intrinsics.areEqual(this.categoryLabel, otpHistoryEntity.categoryLabel) && this.confidence == otpHistoryEntity.confidence && Intrinsics.areEqual(this.messagePreview, otpHistoryEntity.messagePreview) && this.timestamp == otpHistoryEntity.timestamp;
    }

    public final String getCategoryLabel() {
        return this.categoryLabel;
    }

    public final int getConfidence() {
        return this.confidence;
    }

    public final long getId() {
        return this.id;
    }

    public final String getMessagePreview() {
        return this.messagePreview;
    }

    public final String getNormalizedCode() {
        return this.normalizedCode;
    }

    public final String getOriginalCode() {
        return this.originalCode;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + this.normalizedCode.hashCode()) * 31) + this.originalCode.hashCode()) * 31) + this.serviceName.hashCode()) * 31) + this.categoryLabel.hashCode()) * 31) + Integer.hashCode(this.confidence)) * 31) + this.messagePreview.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "OtpHistoryEntity(id=" + this.id + ", normalizedCode=" + this.normalizedCode + ", originalCode=" + this.originalCode + ", serviceName=" + this.serviceName + ", categoryLabel=" + this.categoryLabel + ", confidence=" + this.confidence + ", messagePreview=" + this.messagePreview + ", timestamp=" + this.timestamp + ")";
    }
}
