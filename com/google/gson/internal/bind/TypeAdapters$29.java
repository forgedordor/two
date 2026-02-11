package com.google.gson.internal.bind;

import defpackage.esyd;
import defpackage.esyv;
import defpackage.esyw;
import defpackage.etcz;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class TypeAdapters$29 implements esyw {
    final /* synthetic */ Class a;
    final /* synthetic */ esyv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypeAdapters$29(Class cls, esyv esyvVar) {
        this.a = cls;
        this.b = esyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyw
    public final esyv a(esyd esydVar, etcz etczVar) {
        if (etczVar.a == this.a) {
            return this.b;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        esyv esyvVar = this.b;
        return "Factory[type=" + this.a.getName() + ",adapter=" + esyvVar.toString() + "]";
    }
}
