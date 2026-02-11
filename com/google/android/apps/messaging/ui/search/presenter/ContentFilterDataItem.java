package com.google.android.apps.messaging.ui.search.presenter;

import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;
import defpackage.byas;
import defpackage.cqnc;
import defpackage.daak;
import defpackage.dabs;
import defpackage.dabw;
import defpackage.eksl;
import defpackage.eksp;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ContentFilterDataItem extends SearchFilterDataItem implements dabw, daak {
    private static final eksp d = eksp.c("BugleSearch");
    public final dabs a;
    private final Resources e;
    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ContentFilterDataItem(SearchQuery.ContentSearchFilter contentSearchFilter, Resources resources, int i, int i2) {
        super(contentSearchFilter, "", "");
        this.e = resources;
        this.f = i;
        this.a = new dabs(resources, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabr
    public final int b() {
        switch (a().a) {
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            default:
                return 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabw
    public final int c() {
        int i = a().a;
        if (i == 2) {
            return R.drawable.quantum_gm_ic_image_vd_theme_24;
        }
        if (i == 3) {
            return R.drawable.quantum_gm_ic_movie_vd_theme_24;
        }
        if (i == 4) {
            return R.drawable.quantum_gm_ic_link_vd_theme_24;
        }
        if (i == 5) {
            return R.drawable.quantum_gm_ic_place_vd_theme_24;
        }
        eksl ekslVar = (eksl) d.j();
        ekslVar.X(cqnc.Y, Integer.valueOf(i));
        ((eksl) ekslVar.h("com/google/android/apps/messaging/ui/search/presenter/ContentFilterDataItem", "getSuggestionIconResourceId", 74, "ContentFilterDataItem.java")).q("Unknown content type. Returning default icon.");
        return R.drawable.quantum_gm_ic_search_vd_theme_24;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Lcom/google/android/apps/messaging/shared/datamodel/search/common/SearchQuery$SearchFilter; */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final SearchQuery.ContentSearchFilter a() {
        return (SearchQuery.ContentSearchFilter) this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    public final String e() {
        return this.e.getString(this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    public final String f() {
        return this.e.getString(this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.daak
    public final byas gn() {
        int i = a().a;
        if (i == 2) {
            return byas.h;
        }
        if (i == 3) {
            return byas.i;
        }
        if (i == 4) {
            return byas.k;
        }
        if (i == 5) {
            return byas.j;
        }
        throw new IllegalArgumentException("Unknown position for " + a().a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    public final String toString() {
        return e();
    }
}
