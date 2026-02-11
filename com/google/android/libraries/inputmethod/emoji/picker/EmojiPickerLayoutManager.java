package com.google.android.libraries.inputmethod.emoji.picker;

import android.support.v7.widget.GridLayoutManager;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class EmojiPickerLayoutManager extends GridLayoutManager {
    public boolean J;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EmojiPickerLayoutManager(int i) {
        super(i, 1);
        this.J = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.wb
    public final boolean ae() {
        return this.J && super.ae();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.wb
    public final boolean af() {
        return this.J && super.af();
    }
}
