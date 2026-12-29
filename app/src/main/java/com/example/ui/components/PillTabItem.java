package com.example.ui.components;

import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FintechComponents.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/example/ui/components/PillTabItem;", "", "route", "", "label", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "testTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "getLabel", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTestTag", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final /* data */ class PillTabItem {
    public static final int $stable = 0;
    private final ImageVector icon;
    private final String label;
    private final String route;
    private final String testTag;

    public PillTabItem(String route, String label, ImageVector icon, String testTag) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        this.route = route;
        this.label = label;
        this.icon = icon;
        this.testTag = testTag;
    }

    public static /* synthetic */ PillTabItem copy$default(PillTabItem pillTabItem, String str, String str2, ImageVector imageVector, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pillTabItem.route;
        }
        if ((i & 2) != 0) {
            str2 = pillTabItem.label;
        }
        if ((i & 4) != 0) {
            imageVector = pillTabItem.icon;
        }
        if ((i & 8) != 0) {
            str3 = pillTabItem.testTag;
        }
        return pillTabItem.copy(str, str2, imageVector, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTestTag() {
        return this.testTag;
    }

    public final PillTabItem copy(String route, String label, ImageVector icon, String testTag) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        return new PillTabItem(route, label, icon, testTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillTabItem)) {
            return false;
        }
        PillTabItem pillTabItem = (PillTabItem) other;
        return Intrinsics.areEqual(this.route, pillTabItem.route) && Intrinsics.areEqual(this.label, pillTabItem.label) && Intrinsics.areEqual(this.icon, pillTabItem.icon) && Intrinsics.areEqual(this.testTag, pillTabItem.testTag);
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRoute() {
        return this.route;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    public int hashCode() {
        return (((((this.route.hashCode() * 31) + this.label.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.testTag.hashCode();
    }

    public String toString() {
        return "PillTabItem(route=" + this.route + ", label=" + this.label + ", icon=" + this.icon + ", testTag=" + this.testTag + ")";
    }
}
