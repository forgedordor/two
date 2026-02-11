package defpackage;

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aufj {
    public final aufe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aufj(aufe aufeVar) {
        this.a = aufeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ aufh a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (aufh) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ evwn b() {
        List listUnmodifiableList = DesugarCollections.unmodifiableList(((aufh) this.a.instance).m);
        listUnmodifiableList.getClass();
        return new evwn(listUnmodifiableList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(eyga eygaVar) {
        aufe aufeVar = this.a;
        aufeVar.copyOnWrite();
        aufh aufhVar = (aufh) aufeVar.instance;
        evsy evsyVar = aufh.a;
        aufhVar.l = eygaVar;
        aufhVar.c |= 1024;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(awso awsoVar) {
        aufe aufeVar = this.a;
        aufeVar.copyOnWrite();
        aufh aufhVar = (aufh) aufeVar.instance;
        evsy evsyVar = aufh.a;
        aufhVar.g = awsoVar;
        aufhVar.c |= 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(axfx axfxVar) {
        aufe aufeVar = this.a;
        aufeVar.copyOnWrite();
        aufh aufhVar = (aufh) aufeVar.instance;
        evsy evsyVar = aufh.a;
        aufhVar.i = axfxVar;
        aufhVar.c |= 128;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(awky awkyVar) {
        aufe aufeVar = this.a;
        aufeVar.copyOnWrite();
        aufh aufhVar = (aufh) aufeVar.instance;
        evsy evsyVar = aufh.a;
        aufhVar.e = awkyVar;
        aufhVar.c |= 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void g(aubt aubtVar) {
        this.a.c(aubtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void h() {
        aufe aufeVar = this.a;
        aufeVar.copyOnWrite();
        aufh aufhVar = (aufh) aufeVar.instance;
        evsy evsyVar = aufh.a;
        aufhVar.m = aufh.emptyProtobufList();
    }
}
