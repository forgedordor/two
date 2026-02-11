package com.google.android.apps.messaging.ui.search.presenter;

import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ConversationFilterDataItem extends SearchFilterDataItem {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConversationFilterDataItem(SearchQuery.ConversationSearchFilter conversationSearchFilter) {
        super(conversationSearchFilter, "", "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabr
    public final int b() {
        return 9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Lcom/google/android/apps/messaging/shared/datamodel/search/common/SearchQuery$SearchFilter; */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final SearchQuery.ConversationSearchFilter a() {
        return (SearchQuery.ConversationSearchFilter) this.b;
    }
}
