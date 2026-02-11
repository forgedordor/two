package com.android.vcard;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class VCardParser {
    public abstract void addInterpreter(VCardInterpreter vCardInterpreter);

    public abstract void cancel();

    public abstract void parse(InputStream inputStream);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void parse(InputStream inputStream, VCardInterpreter vCardInterpreter) {
        addInterpreter(vCardInterpreter);
        parse(inputStream);
    }

    public abstract void parseOne(InputStream inputStream);
}
