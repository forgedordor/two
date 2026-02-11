package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbeg implements alff {
    public final String a;
    public final String b;
    private final String c;
    private final alfd d = alfd.l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbeg(SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData) {
        this.c = smartSuggestionItemSuggestionData.a;
        this.a = smartSuggestionItemSuggestionData.d();
        this.b = smartSuggestionItemSuggestionData.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alff
    public final alfd a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alff
    public final String b() {
        return this.c;
    }
}
