package com.example.system;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.example.domain.otp.OtpExtractionResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmsInboxReader.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/example/system/InboxOtpCandidate;", "", "sender", "", "body", "timestamp", "", "extraction", "Lcom/example/domain/otp/OtpExtractionResult$Success;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/example/domain/otp/OtpExtractionResult$Success;)V", "getSender", "()Ljava/lang/String;", "getBody", "getTimestamp", "()J", "getExtraction", "()Lcom/example/domain/otp/OtpExtractionResult$Success;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final /* data */ class InboxOtpCandidate {
    public static final int $stable = OtpExtractionResult.Success.$stable;
    private final String body;
    private final OtpExtractionResult.Success extraction;
    private final String sender;
    private final long timestamp;

    public InboxOtpCandidate(String sender, String body, long j, OtpExtractionResult.Success extraction) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(extraction, "extraction");
        this.sender = sender;
        this.body = body;
        this.timestamp = j;
        this.extraction = extraction;
    }

    public static /* synthetic */ InboxOtpCandidate copy$default(InboxOtpCandidate inboxOtpCandidate, String str, String str2, long j, OtpExtractionResult.Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inboxOtpCandidate.sender;
        }
        if ((i & 2) != 0) {
            str2 = inboxOtpCandidate.body;
        }
        if ((i & 4) != 0) {
            j = inboxOtpCandidate.timestamp;
        }
        if ((i & 8) != 0) {
            success = inboxOtpCandidate.extraction;
        }
        OtpExtractionResult.Success success2 = success;
        return inboxOtpCandidate.copy(str, str2, j, success2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component4, reason: from getter */
    public final OtpExtractionResult.Success getExtraction() {
        return this.extraction;
    }

    public final InboxOtpCandidate copy(String sender, String body, long timestamp, OtpExtractionResult.Success extraction) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(extraction, "extraction");
        return new InboxOtpCandidate(sender, body, timestamp, extraction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InboxOtpCandidate)) {
            return false;
        }
        InboxOtpCandidate inboxOtpCandidate = (InboxOtpCandidate) other;
        return Intrinsics.areEqual(this.sender, inboxOtpCandidate.sender) && Intrinsics.areEqual(this.body, inboxOtpCandidate.body) && this.timestamp == inboxOtpCandidate.timestamp && Intrinsics.areEqual(this.extraction, inboxOtpCandidate.extraction);
    }

    public final String getBody() {
        return this.body;
    }

    public final OtpExtractionResult.Success getExtraction() {
        return this.extraction;
    }

    public final String getSender() {
        return this.sender;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((this.sender.hashCode() * 31) + this.body.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.extraction.hashCode();
    }

    public String toString() {
        return "InboxOtpCandidate(sender=" + this.sender + ", body=" + this.body + ", timestamp=" + this.timestamp + ", extraction=" + this.extraction + ")";
    }
}
