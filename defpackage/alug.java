package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class alug implements alrj {
    public final eygg b;
    private final eygg c;
    private final eygg d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alug(eygg eyggVar, eygg eyggVar2, eygg eyggVar3) {
        this.c = eyggVar;
        this.d = eyggVar2;
        this.b = eyggVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final Optional A(ParticipantsTable.BindData bindData) {
        return bbcf.c(alnz.t(bindData.V(), bindData.T())) ? Optional.empty() : Optional.of(q(bindData));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm a(String str) {
        return ((alpa) this.c.b()).a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm b(aubq aubqVar) {
        return ((alpa) this.c.b()).b(aubqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm c(String str, ejxr ejxrVar) {
        return ((alpa) this.c.b()).c(str, ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm d(final dggk dggkVar) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).d(dggkVar), new ejxr() { // from class: alty
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).d(dggkVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm e(String str, String str2, String str3, boolean z, String str4, ejxr ejxrVar) {
        return ((alpa) this.c.b()).e(str, str2, str3, z, str4, ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm f() {
        return ((alpa) this.c.b()).f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm g(alqm alqmVar, ejxr ejxrVar) {
        return ((alpa) this.c.b()).g(alqmVar, ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    @Deprecated
    public final alqm h(alqm alqmVar, String str) {
        return ((alpa) this.c.b()).h(alqmVar, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm i(alqm alqmVar, boolean z) {
        return ((alpa) this.c.b()).i(alqmVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm j(alqm alqmVar, int i) {
        return ((alpa) this.c.b()).j(alqmVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alfq
    public final alqm k(alqm alqmVar) {
        return ((alpa) this.c.b()).k(alqmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm l() {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).l(), new ejxr() { // from class: alts
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).l();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm m() {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).m(), new ejxr() { // from class: aluf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).m();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm n(final String str) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).n(str), new ejxr() { // from class: aluc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).n(str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm o(final ParticipantsTable.BindData bindData) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).o(bindData), new ejxr() { // from class: altu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).o(bindData);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm p(final String str) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).p(str), new ejxr() { // from class: altx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).p(str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm q(final ParticipantsTable.BindData bindData) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).q(bindData), new ejxr() { // from class: alue
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).q(bindData);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm r(final String str) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).r(str), new ejxr() { // from class: alud
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).r(str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm s(final qxf qxfVar) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).s(qxfVar), new ejxr() { // from class: altv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).s(qxfVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm t(final ParticipantsTable.BindData bindData) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).t(bindData), new ejxr() { // from class: altw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).t(bindData);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm u(final String str, final int i) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).u(str, i), new ejxr() { // from class: alua
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).u(str, i);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm v() {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).v(), new ejxr() { // from class: altz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).v();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm w(final alqm alqmVar) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).x(alqmVar), new ejxr() { // from class: altt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).x(alqmVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final alqm x(final alqm alqmVar) {
        return ((alpa) this.c.b()).l(((alsn) this.d.b()).x(alqmVar), new ejxr() { // from class: alub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((altr) this.a.b.b()).x(alqmVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.alrj
    public final ekgb y(List list) {
        ekfw ekfwVar = new ekfw();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ekfwVar.h(q((ParticipantsTable.BindData) it.next()));
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.alrj
    public final ekgb z(asrg asrgVar) {
        ekfw ekfwVar = new ekfw();
        if (asrgVar.d()) {
            ekgb ekgbVarC = asrgVar.c();
            int size = ekgbVarC.size();
            for (int i = 0; i < size; i++) {
                ekfwVar.h(((alpa) this.c.b()).b((aubq) ekgbVarC.get(i)));
            }
        } else {
            ekfwVar.h(((alpa) this.c.b()).b(asrgVar.a()));
        }
        return ekfwVar.g();
    }
}
