package com.example.ui.screens;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/example/ui/screens/SampleSmsPreset;", "", "label", "", "sender", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getSender", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
final /* data */ class SampleSmsPreset {
    private final String body;
    private final String label;
    private final String sender;

    public SampleSmsPreset(String label, String sender, String body) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        this.label = label;
        this.sender = sender;
        this.body = body;
    }

    public static /* synthetic */ SampleSmsPreset copy$default(SampleSmsPreset sampleSmsPreset, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sampleSmsPreset.label;
        }
        if ((i & 2) != 0) {
            str2 = sampleSmsPreset.sender;
        }
        if ((i & 4) != 0) {
            str3 = sampleSmsPreset.body;
        }
        return sampleSmsPreset.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final SampleSmsPreset copy(String label, String sender, String body) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        return new SampleSmsPreset(label, sender, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SampleSmsPreset)) {
            return false;
        }
        SampleSmsPreset sampleSmsPreset = (SampleSmsPreset) other;
        return Intrinsics.areEqual(this.label, sampleSmsPreset.label) && Intrinsics.areEqual(this.sender, sampleSmsPreset.sender) && Intrinsics.areEqual(this.body, sampleSmsPreset.body);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSender() {
        return this.sender;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.sender.hashCode()) * 31) + this.body.hashCode();
    }

    public String toString() {
        return "SampleSmsPreset(label=" + this.label + ", sender=" + this.sender + ", body=" + this.body + ")";
    }
}
