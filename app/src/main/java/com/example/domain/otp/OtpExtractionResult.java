package com.example.domain.otp;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtpExtractionResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\tÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, d2 = {"Lcom/example/domain/otp/OtpExtractionResult;", "", "<init>", "()V", "Success", "Ignored", "NotFound", "Lcom/example/domain/otp/OtpExtractionResult$Ignored;", "Lcom/example/domain/otp/OtpExtractionResult$NotFound;", "Lcom/example/domain/otp/OtpExtractionResult$Success;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public abstract class OtpExtractionResult {
    public static final int $stable = 8;

    /* compiled from: OtpExtractionResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/example/domain/otp/OtpExtractionResult$Ignored;", "Lcom/example/domain/otp/OtpExtractionResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class Ignored extends OtpExtractionResult {
        public static final int $stable = 0;
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ignored(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Ignored copy$default(Ignored ignored, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ignored.reason;
            }
            return ignored.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Ignored copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Ignored(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ignored) && Intrinsics.areEqual(this.reason, ((Ignored) other).reason);
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Ignored(reason=" + this.reason + ")";
        }
    }

    /* compiled from: OtpExtractionResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/example/domain/otp/OtpExtractionResult$NotFound;", "Lcom/example/domain/otp/OtpExtractionResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class NotFound extends OtpExtractionResult {
        public static final int $stable = 0;
        public static final NotFound INSTANCE = new NotFound();

        private NotFound() {
            super(null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotFound)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2023520362;
        }

        public String toString() {
            return "NotFound";
        }
    }

    /* compiled from: OtpExtractionResult.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eÊ\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/example/domain/otp/OtpExtractionResult$Success;", "Lcom/example/domain/otp/OtpExtractionResult;", "normalizedCode", "", "originalCode", "rawMatchedToken", "confidence", "", "detectedService", "categoryLabel", "matchedKeyword", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNormalizedCode", "()Ljava/lang/String;", "getOriginalCode", "getRawMatchedToken", "getConfidence", "()I", "getDetectedService", "getCategoryLabel", "getMatchedKeyword", "codeForClipboard", "keepOriginalDigits", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class Success extends OtpExtractionResult {
        public static final int $stable = 0;
        private final String categoryLabel;
        private final int confidence;
        private final String detectedService;
        private final String matchedKeyword;
        private final String normalizedCode;
        private final String originalCode;
        private final String rawMatchedToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String normalizedCode, String originalCode, String rawMatchedToken, int i, String str, String categoryLabel, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(normalizedCode, "normalizedCode");
            Intrinsics.checkNotNullParameter(originalCode, "originalCode");
            Intrinsics.checkNotNullParameter(rawMatchedToken, "rawMatchedToken");
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            this.normalizedCode = normalizedCode;
            this.originalCode = originalCode;
            this.rawMatchedToken = rawMatchedToken;
            this.confidence = i;
            this.detectedService = str;
            this.categoryLabel = categoryLabel;
            this.matchedKeyword = str2;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = success.normalizedCode;
            }
            if ((i2 & 2) != 0) {
                str2 = success.originalCode;
            }
            if ((i2 & 4) != 0) {
                str3 = success.rawMatchedToken;
            }
            if ((i2 & 8) != 0) {
                i = success.confidence;
            }
            if ((i2 & 16) != 0) {
                str4 = success.detectedService;
            }
            if ((i2 & 32) != 0) {
                str5 = success.categoryLabel;
            }
            if ((i2 & 64) != 0) {
                str6 = success.matchedKeyword;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            String str10 = str3;
            return success.copy(str, str2, str10, i, str9, str7, str8);
        }

        public final String codeForClipboard(boolean keepOriginalDigits) {
            return keepOriginalDigits ? this.originalCode : this.normalizedCode;
        }

        /* renamed from: component1, reason: from getter */
        public final String getNormalizedCode() {
            return this.normalizedCode;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOriginalCode() {
            return this.originalCode;
        }

        /* renamed from: component3, reason: from getter */
        public final String getRawMatchedToken() {
            return this.rawMatchedToken;
        }

        /* renamed from: component4, reason: from getter */
        public final int getConfidence() {
            return this.confidence;
        }

        /* renamed from: component5, reason: from getter */
        public final String getDetectedService() {
            return this.detectedService;
        }

        /* renamed from: component6, reason: from getter */
        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        /* renamed from: component7, reason: from getter */
        public final String getMatchedKeyword() {
            return this.matchedKeyword;
        }

        public final Success copy(String normalizedCode, String originalCode, String rawMatchedToken, int confidence, String detectedService, String categoryLabel, String matchedKeyword) {
            Intrinsics.checkNotNullParameter(normalizedCode, "normalizedCode");
            Intrinsics.checkNotNullParameter(originalCode, "originalCode");
            Intrinsics.checkNotNullParameter(rawMatchedToken, "rawMatchedToken");
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            return new Success(normalizedCode, originalCode, rawMatchedToken, confidence, detectedService, categoryLabel, matchedKeyword);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.normalizedCode, success.normalizedCode) && Intrinsics.areEqual(this.originalCode, success.originalCode) && Intrinsics.areEqual(this.rawMatchedToken, success.rawMatchedToken) && this.confidence == success.confidence && Intrinsics.areEqual(this.detectedService, success.detectedService) && Intrinsics.areEqual(this.categoryLabel, success.categoryLabel) && Intrinsics.areEqual(this.matchedKeyword, success.matchedKeyword);
        }

        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        public final int getConfidence() {
            return this.confidence;
        }

        public final String getDetectedService() {
            return this.detectedService;
        }

        public final String getMatchedKeyword() {
            return this.matchedKeyword;
        }

        public final String getNormalizedCode() {
            return this.normalizedCode;
        }

        public final String getOriginalCode() {
            return this.originalCode;
        }

        public final String getRawMatchedToken() {
            return this.rawMatchedToken;
        }

        public int hashCode() {
            return (((((((((((this.normalizedCode.hashCode() * 31) + this.originalCode.hashCode()) * 31) + this.rawMatchedToken.hashCode()) * 31) + Integer.hashCode(this.confidence)) * 31) + (this.detectedService == null ? 0 : this.detectedService.hashCode())) * 31) + this.categoryLabel.hashCode()) * 31) + (this.matchedKeyword != null ? this.matchedKeyword.hashCode() : 0);
        }

        public String toString() {
            return "Success(normalizedCode=" + this.normalizedCode + ", originalCode=" + this.originalCode + ", rawMatchedToken=" + this.rawMatchedToken + ", confidence=" + this.confidence + ", detectedService=" + this.detectedService + ", categoryLabel=" + this.categoryLabel + ", matchedKeyword=" + this.matchedKeyword + ")";
        }
    }

    private OtpExtractionResult() {
    }

    public /* synthetic */ OtpExtractionResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
