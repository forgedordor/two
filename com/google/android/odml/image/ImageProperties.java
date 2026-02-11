package com.google.android.odml.image;

import defpackage.eexr;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ImageProperties {

    /* compiled from: PG */
    public static abstract class Builder {
        abstract ImageProperties build();

        abstract Builder setImageFormat(int i);

        abstract Builder setStorageType(int i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Builder builder() {
        return new eexr();
    }

    public abstract int a();

    public abstract int b();
}
