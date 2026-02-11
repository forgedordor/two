package com.google.android.apps.messaging.ui.search.presenter;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;
import defpackage.dabw;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class FreeTextFilterDataItem extends SearchFilterDataItem implements dabw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FreeTextFilterDataItem(SearchQuery.FreeTextSearchFilter freeTextSearchFilter, String str) {
        super(freeTextSearchFilter, freeTextSearchFilter.a, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabr
    public final int b() {
        return 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabw
    public final int c() {
        return R.drawable.quantum_gm_ic_search_vd_theme_24;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Lcom/google/android/apps/messaging/shared/datamodel/search/common/SearchQuery$SearchFilter; */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final SearchQuery.FreeTextSearchFilter a() {
        return (SearchQuery.FreeTextSearchFilter) this.b;
    }
}
