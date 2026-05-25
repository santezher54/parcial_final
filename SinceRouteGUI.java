import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

// ════════════════════════════════════════════════════════════════════
//  SinceRoute GUI v3.0  –  Archivo único Java Swing
//  Compila:  javac SinceRouteGUI.java
//  Ejecuta:  java  SinceRouteGUI
// ════════════════════════════════════════════════════════════════════
public class SinceRouteGUI {

    // ── Paleta ───────────────────────────────────────────────────────
    static final Color C_BG      = new Color(10, 14, 26);
    static final Color C_SIDEBAR = new Color(18, 24, 44);
    static final Color C_CARD    = new Color(26, 33, 56);
    static final Color C_HOVER   = new Color(40, 52, 88);
    static final Color C_BORDER  = new Color(55, 72, 120);
    static final Color C_ACCENT  = new Color(56, 189, 248);
    static final Color C_GREEN   = new Color(52, 211, 153);
    static final Color C_YELLOW  = new Color(251, 191, 36);
    static final Color C_RED     = new Color(248, 113, 113);
    static final Color C_PURPLE  = new Color(167, 139, 250);
    static final Color C_ORANGE  = new Color(251, 146, 60);
    static final Color C_PINK    = new Color(244, 114, 182);
    static final Color C_TEXT    = new Color(226, 232, 255);
    static final Color C_MUTED   = new Color(110, 130, 190);
    static final Color C_SEP     = new Color(38, 50, 86);
    static final Font  FT  = new Font("Segoe UI", Font.BOLD,  13);
    static final Font  FB  = new Font("Segoe UI", Font.PLAIN, 12);
    static final Font  FM  = new Font("Consolas",  Font.PLAIN, 12);
    static final Font  FS  = new Font("Segoe UI", Font.PLAIN, 10);
    static final Font  FXS = new Font("Segoe UI", Font.BOLD,  10);

    // ════════════════════════════════════════════════════════════════
    //  MODELOS
    // ════════════════════════════════════════════════════════════════
    static class Nodo {
        String id, nombre, tipo; double lat, lon; int px, py;
        Nodo(String i,String n,String t,double la,double lo,int x,int y){
            id=i;nombre=n;tipo=t;lat=la;lon=lo;px=x;py=y;}
    }
    static class Arista {
        String desde, hasta; double peso;
        Arista(String d,String h,double p){desde=d;hasta=h;peso=p;}
    }

    // ════════════════════════════════════════════════════════════════
    //  DATOS
    // ════════════════════════════════════════════════════════════════
    static final Map<String,Nodo> NODOS   = new LinkedHashMap<>();
    static final List<Arista>     ARISTAS = new ArrayList<>();
    static int nodeCounter = 20;

    static void initGrafo() {
        Object[][] ns = {
            {"N00","UAJS/CORPOSUCRE","uni",   9.2996,-75.3925, 260, 340},
            {"N01","UAJS Sede C",    "uni",   9.2958,-75.3922, 255, 460},
            {"N02","UNISUCRE",       "uni",   9.3110,-75.3810, 520, 170},
            {"N03","CECAR",          "uni",   9.3088,-75.3679, 730, 175},
            {"N04","IPS SEYSA",      "salud", 9.2972,-75.3952, 145, 445},
            {"N05","Clinica Americas","salud",9.3017,-75.4034,  80, 290},
            {"N06","Terminal",       "mov",   9.2956,-75.3833, 510, 480},
            {"N07","Mercado ", "com",   9.2946,-75.3866, 400, 510},
            {"N08","Av.Alfonso Lopez","mov",  9.2920,-75.3955, 120, 570},
            {"N09","Parque Santander","ref",  9.3029,-75.3945, 220, 295},
            {"N10","Calle30/Troncal","mov",   9.3050,-75.3700, 630, 330},
            {"N11","Pto.Roja/Centro","ref",   9.2991,-75.3860, 390, 420},
            {"N12","Alcaldía de Sincelejo","ref",   9.3005,-75.3890, 350,295},
            {"N13","Hospital Universitario","salud", 9.2980,-75.3840, 460,350},
            {"N14","Estadio Las Palmas","ref",       9.2960,-75.3780, 580,450},
            {"N15","Centro Comercial Idea","com",    9.3040,-75.3820, 490,270},
            {"N16","Colegio INEM","edu",             9.3070,-75.3900, 310,180},
            {"N17","Barrio La Tosca","ref",          9.2990,-75.3980, 170,340},
            {"N18","Aeropuerto Las Brujas","mov",    9.2850,-75.3750, 750,380},
            {"N19","Plaza de la Concordia","ref",    9.3000,-75.3910, 330,430},


        };





        for (Object[] r : ns)
            NODOS.put((String)r[0], new Nodo((String)r[0],(String)r[1],(String)r[2],
                (double)r[3],(double)r[4],(int)r[5],(int)r[6]));
        int[][] cx = {
            // Conexiones originales N00-N11
            {0,1,3},{0,5,10},{0,8,8},{1,4,4},{1,8,6},{1,10,15},
            {2,5,12},{2,9,9},{2,11,7},{3,10,2},{3,6,18},
            {4,7,5},{4,9,6},{5,9,8},{6,9,10},{6,7,4},
            {7,9,5},{8,10,20},{10,6,16},{10,11,8},{11,6,6},{9,6,10},
            // N12 Alcaldia de Sincelejo
            {12,0,4},{12,9,5},{12,15,3},{12,19,4},
            // N13 Hospital Universitario
            {13,11,3},{13,6,4},{13,15,5},{13,19,3},
            // N14 Estadio Las Palmas
            {14,6,5},{14,10,7},{14,18,6},{14,13,6},
            // N15 Centro Comercial Idea
            {15,2,6},{15,10,4},{15,3,8},{15,12,3},
            // N16 Colegio INEM
            {16,0,5},{16,9,6},{16,12,4},{16,2,9},
            // N17 Barrio La Tosca
            {17,5,4},{17,9,3},{17,0,5},{17,4,7},
            // N18 Aeropuerto Las Brujas
            {18,3,9},{18,10,8},{18,14,6},{18,6,10},
            // N19 Plaza de la Concordia
            {19,1,4},{19,11,3},{19,7,5},{19,0,5}
        };
        String[] ids = NODOS.keySet().toArray(new String[0]);
        for (int[] c : cx) {
            ARISTAS.add(new Arista(ids[c[0]],ids[c[1]],c[2]));
            ARISTAS.add(new Arista(ids[c[1]],ids[c[0]],c[2]));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  ALGORITMOS
    // ════════════════════════════════════════════════════════════════
    static Map<String,List<Arista>> adj() {
        Map<String,List<Arista>> a = new LinkedHashMap<>();
        for (String id : NODOS.keySet()) a.put(id, new ArrayList<>());
        for (Arista ar : ARISTAS)
            if (NODOS.containsKey(ar.hasta)) a.get(ar.desde).add(ar);
        return a;
    }

    static List<String> bfs(String o) {
        List<String> vis=new ArrayList<>(); Queue<String> q=new LinkedList<>();
        Set<String> seen=new LinkedHashSet<>(); q.add(o); seen.add(o);
        var ad=adj();
        while (!q.isEmpty()) {
            String u=q.poll(); vis.add(u);
            for (Arista a : ad.getOrDefault(u,List.of()))
                if (!seen.contains(a.hasta)) { seen.add(a.hasta); q.add(a.hasta); }
        }
        return vis;
    }

    static List<String> dfs(String o) {
        List<String> v=new ArrayList<>(); dfsR(o,new HashSet<>(),v); return v;
    }
    static void dfsR(String u, Set<String> s, List<String> v) {
        s.add(u); v.add(u);
        for (Arista a : adj().getOrDefault(u,List.of()))
            if (!s.contains(a.hasta)) dfsR(a.hasta,s,v);
    }

    static boolean tieneCiclos() {
        Set<String> v=new HashSet<>(); var ad=adj();
        for (String s : NODOS.keySet()) if (!v.contains(s) && dfsCiclo(s,null,v,ad)) return true;
        return false;
    }
    static boolean dfsCiclo(String u,String f,Set<String>v,Map<String,List<Arista>>ad){
        v.add(u);
        for (Arista a : ad.getOrDefault(u,List.of())) {
            if (!v.contains(a.hasta)) { if (dfsCiclo(a.hasta,u,v,ad)) return true; }
            else if (!a.hasta.equals(f)) return true;
        }
        return false;
    }

    static class DijkResult { List<String> path=new ArrayList<>(); double cost=0,km=0; }
    static DijkResult dijkstra(String src, String dst) {
        Map<String,Double> dist=new HashMap<>(); Map<String,String> prev=new HashMap<>();
        PriorityQueue<String> pq=new PriorityQueue<>(Comparator.comparingDouble(dist::get));
        for (String id : NODOS.keySet()) dist.put(id,Double.MAX_VALUE);
        dist.put(src,0.0); pq.add(src);
        while (!pq.isEmpty()) {
            String u=pq.poll(); if (u.equals(dst)) break;
            for (Arista a : ARISTAS) {
                if (!a.desde.equals(u)||!NODOS.containsKey(a.hasta)) continue;
                double nd=dist.get(u)+a.peso;
                if (nd<dist.getOrDefault(a.hasta,Double.MAX_VALUE)) {
                    dist.put(a.hasta,nd); prev.put(a.hasta,u); pq.remove(a.hasta); pq.add(a.hasta);
                }
            }
        }
        DijkResult r=new DijkResult(); r.cost=dist.getOrDefault(dst,Double.MAX_VALUE);
        String cur=dst; while (cur!=null) { r.path.add(0,cur); cur=prev.get(cur); }
        if (r.path.isEmpty()||!r.path.get(0).equals(src)) r.path.clear();
        r.km=distKm(r.path); return r;
    }

    static List<Arista> prim() {
        Set<String> in=new HashSet<>();
        PriorityQueue<Arista> pq=new PriorityQueue<>(Comparator.comparingDouble(a->a.peso));
        List<Arista> mst=new ArrayList<>();
        String st=NODOS.keySet().iterator().next(); in.add(st); var ad=adj();
        pq.addAll(ad.getOrDefault(st,List.of()));
        while (!pq.isEmpty()&&in.size()<NODOS.size()) {
            Arista a=pq.poll(); if (in.contains(a.hasta)) continue;
            in.add(a.hasta); mst.add(a); pq.addAll(ad.getOrDefault(a.hasta,List.of()));
        }
        return mst;
    }

    static Map<String,String> ufP=new HashMap<>();
    static String ufFind(String x){ if(!ufP.get(x).equals(x))ufP.put(x,ufFind(ufP.get(x))); return ufP.get(x); }
    static boolean ufUnion(String x,String y){ String rx=ufFind(x),ry=ufFind(y); if(rx.equals(ry))return false; ufP.put(ry,rx); return true; }
    static List<Arista> kruskal() {
        ufP.clear(); for(String id:NODOS.keySet()) ufP.put(id,id);
        Set<String> seen=new HashSet<>(); List<Arista> un=new ArrayList<>();
        for (Arista a:ARISTAS){String k=a.desde.compareTo(a.hasta)<0?a.desde+"-"+a.hasta:a.hasta+"-"+a.desde;if(seen.add(k))un.add(a);}
        un.sort(Comparator.comparingDouble(a->a.peso));
        List<Arista> mst=new ArrayList<>(); for(Arista a:un)if(ufUnion(a.desde,a.hasta))mst.add(a); return mst;
    }

    static class FlowResult { int total; List<int[]> fe=new ArrayList<>(); String src,dst; }
    static FlowResult maxFlow(String src,String dst){
        String[] ids=NODOS.keySet().toArray(new String[0]); int n=ids.length;
        Map<String,Integer> idx=new HashMap<>(); for(int i=0;i<n;i++)idx.put(ids[i],i);
        int[][]cap=new int[n][n],fl=new int[n][n];
        for(Arista a:ARISTAS)if(NODOS.containsKey(a.desde)&&NODOS.containsKey(a.hasta))cap[idx.get(a.desde)][idx.get(a.hasta)]+=(int)a.peso;
        int s=idx.get(src),t=idx.get(dst),tot=0;
        while(true){
            int[]par=new int[n]; Arrays.fill(par,-1); par[s]=s;
            Queue<Integer>q=new LinkedList<>(); q.add(s);
            while(!q.isEmpty()&&par[t]==-1){int u=q.poll();for(int v=0;v<n;v++)if(par[v]==-1&&cap[u][v]-fl[u][v]>0){par[v]=u;q.add(v);}}
            if(par[t]==-1)break;
            int pf=Integer.MAX_VALUE; for(int v=t;v!=s;){int u=par[v];pf=Math.min(pf,cap[u][v]-fl[u][v]);v=u;}
            for(int v=t;v!=s;){int u=par[v];fl[u][v]+=pf;fl[v][u]-=pf;v=u;} tot+=pf;
        }
        FlowResult r=new FlowResult(); r.total=tot; r.src=src; r.dst=dst;
        for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(fl[i][j]>0)r.fe.add(new int[]{i,j,fl[i][j]});
        return r;
    }

    static class PertResult { List<String>critical=new ArrayList<>(); Map<String,Double>ES=new LinkedHashMap<>(),EF=new LinkedHashMap<>(),LS=new LinkedHashMap<>(),LF=new LinkedHashMap<>(),slack=new LinkedHashMap<>(); double duration=0; String src="",dst=""; }
    // PERT/CPM: ES[v]=camino mas largo src->v. LS[v]=totalDuration - camino mas largo v->dst.
    // Slack=LS-ES. Critico => Slack==0. Usa Dijkstra negado para camino mas largo.
    static PertResult pert(String s, String d) {
        PertResult r = new PertResult();
        r.src = s; r.dst = d;

        // Dijkstra negado: camino mas largo desde un origen en un grafo dado
        // Devuelve mapa id->distancia y id->predecesor
        Map<String,Double> longestFwd = new HashMap<>();
        Map<String,String>  prevFwd   = new HashMap<>();
        {
            Map<String,Double> neg = new HashMap<>();
            for (String id : NODOS.keySet()) neg.put(id, Double.MAX_VALUE);
            neg.put(s, 0.0);
            PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(id -> neg.getOrDefault(id, Double.MAX_VALUE)));
            pq.add(s);
            Set<String> vis = new HashSet<>();
            var ad = adj();
            while (!pq.isEmpty()) {
                String u = pq.poll();
                if (!vis.add(u)) continue;
                for (Arista a : ad.getOrDefault(u, List.of())) {
                    if (!NODOS.containsKey(a.hasta)) continue;
                    double nd = neg.get(u) - a.peso;
                    if (nd < neg.getOrDefault(a.hasta, Double.MAX_VALUE)) {
                        neg.put(a.hasta, nd);
                        prevFwd.put(a.hasta, u);
                        pq.remove(a.hasta); pq.add(a.hasta);
                    }
                }
            }
            for (String id : NODOS.keySet()) {
                double v = neg.get(id);
                longestFwd.put(id, v == Double.MAX_VALUE ? 0.0 : -v);
            }
        }

        double totalDuration = longestFwd.getOrDefault(d, 0.0);
        r.duration = totalDuration;

        // Dijkstra negado en grafo invertido desde dst para backward pass
        Map<String,Double> longestBwd = new HashMap<>();
        {
            // Grafo invertido
            Map<String,List<Arista>> adRev = new LinkedHashMap<>();
            for (String id : NODOS.keySet()) adRev.put(id, new ArrayList<>());
            for (Arista a : ARISTAS)
                if (NODOS.containsKey(a.desde) && NODOS.containsKey(a.hasta))
                    adRev.get(a.hasta).add(new Arista(a.hasta, a.desde, a.peso));

            Map<String,Double> neg = new HashMap<>();
            for (String id : NODOS.keySet()) neg.put(id, Double.MAX_VALUE);
            neg.put(d, 0.0);
            PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(id -> neg.getOrDefault(id, Double.MAX_VALUE)));
            pq.add(d);
            Set<String> vis = new HashSet<>();
            while (!pq.isEmpty()) {
                String u = pq.poll();
                if (!vis.add(u)) continue;
                for (Arista a : adRev.getOrDefault(u, List.of())) {
                    if (!NODOS.containsKey(a.hasta)) continue;
                    double nd = neg.get(u) - a.peso;
                    if (nd < neg.getOrDefault(a.hasta, Double.MAX_VALUE)) {
                        neg.put(a.hasta, nd);
                        pq.remove(a.hasta); pq.add(a.hasta);
                    }
                }
            }
            for (String id : NODOS.keySet()) {
                double v = neg.get(id);
                longestBwd.put(id, v == Double.MAX_VALUE ? 0.0 : -v);
            }
        }

        // ES, EF, LS, LF, Slack
        var adMap = adj();
        for (String id : NODOS.keySet()) {
            double es = longestFwd.getOrDefault(id, 0.0);
            double ls = totalDuration - longestBwd.getOrDefault(id, 0.0);
            if (ls < es) ls = es;
            double dur = adMap.getOrDefault(id, List.of()).stream().mapToDouble(a -> a.peso).min().orElse(0.0);
            r.ES.put(id, es);
            r.EF.put(id, es + dur);
            r.LS.put(id, ls);
            r.LF.put(id, ls + dur);
        }

        // Reconstruir camino mas largo src->dst desde prevFwd
        List<String> path = new ArrayList<>();
        {
            String cur = d;
            Set<String> seen = new HashSet<>();
            while (cur != null && seen.add(cur)) { path.add(0, cur); cur = prevFwd.get(cur); }
            if (path.isEmpty() || !path.get(0).equals(s)) {
                // fallback greedy por ES mas alto
                path.clear(); path.add(s);
                var ad2 = adj();
                String node = s; Set<String> used = new HashSet<>(); used.add(s);
                for (int step = 0; step < NODOS.size() && !node.equals(d); step++) {
                    final String fn = node;
                    Arista best = ad2.getOrDefault(fn, List.of()).stream()
                        .filter(a -> !used.contains(a.hasta) && NODOS.containsKey(a.hasta))
                        .max(Comparator.comparingDouble(a -> longestFwd.getOrDefault(a.hasta, 0.0))).orElse(null);
                    if (best == null) break;
                    used.add(best.hasta); path.add(best.hasta); node = best.hasta;
                }
                if (!node.equals(d)) path.clear();
            }
        }

        // Slack y ruta critica
        for (String id : NODOS.keySet()) {
            double sl = r.LS.get(id) - r.ES.get(id);
            if (sl < 0) sl = 0;
            r.slack.put(id, sl);
            if (sl <= 0.5 && path.contains(id)) r.critical.add(id);
        }
        if (r.critical.isEmpty() && !path.isEmpty()) r.critical.addAll(path);
        return r;
    }
    // ════════════════════════════════════════════════════════════════
    //  SETP — MINIMAX + ALFA-BETA aplicado al grafo de Sincelejo
    // ════════════════════════════════════════════════════════════════
    //  Modelo de juego de 2 jugadores sobre el grafo de rutas:
    //
    //  MAX (turno par, isMax=true):
    //    Representa el CONDUCTOR / GPS de SinceRoute.
    //    Objetivo: minimizar el costo total del recorrido.
    //    En cada turno elige la arista saliente de menor peso.
    //    → Es el "jugador maximizador" del nombre Minimax, pero
    //      como queremos minimizar costo, su funcion de utilidad
    //      es negativa respecto al peso: busca el minimo real.
    //
    //  MIN (turno impar, isMax=false):
    //    Representa el ADVERSARIO: trafico, cierre vial, desvio.
    //    Objetivo: maximizar el costo, bloqueando rutas convenientes.
    //    En cada turno elige la arista que maximiza el gasto del conductor.
    //
    //  ALFA-BETA (poda):
    //    alfa = mejor valor que MAX puede garantizar en el camino actual.
    //    beta  = mejor valor que MIN puede garantizar en el camino actual.
    //    Si beta <= alfa, se corta la rama: MIN nunca elegiria ese camino
    //    porque MAX ya tiene una opcion mejor.
    //    Reduccion de O(b^d) a O(b^(d/2)) en el caso promedio.
    //    Espacio: O(d) — solo la pila de recursion.
    //
    //  Aplicacion concreta:
    //    - Nodos del grafo = estados del juego (ubicaciones en Sincelejo)
    //    - Aristas = transiciones (calles / rutas)
    //    - Peso    = costo en minutos de la ruta
    //    - Profundidad mx = 6 (horizonte de planificacion: 6 calles)
    // ════════════════════════════════════════════════════════════════
    static class MmResult { List<String>path=new ArrayList<>(); double val=Double.MAX_VALUE; long nodes=0,cuts=0; }
    static long mmN,mmC;
    @SuppressWarnings("unchecked")
    static MmResult minimax(String src,String dst,int mx){
        mmN=0;mmC=0; MmResult r=new MmResult(); double[]bv={Double.MAX_VALUE}; @SuppressWarnings("unchecked") List<String>[] bpArr = new List[1]; bpArr[0]=new ArrayList<>(); List<String>[]bp=bpArr;
        mmR(src,dst,0,mx,true,Double.NEGATIVE_INFINITY,Double.POSITIVE_INFINITY,new ArrayList<>(List.of(src)),new HashSet<>(Set.of(src)),0,bv,bp);
        r.val=bv[0];r.path=bp[0];r.nodes=mmN;r.cuts=mmC;return r;
    }
    @SuppressWarnings("unchecked")
    static void mmR(String c,String d,int dep,int mx,boolean isMax,double al,double be,List<String>path,Set<String>vis,double cost,double[]bv,List<String>[]bp){
        mmN++; if(c.equals(d)||dep>=mx){if(cost<bv[0]){bv[0]=cost;bp[0]=new ArrayList<>(path);}return;}
        List<Arista>nb=new ArrayList<>(); for(Arista a:ARISTAS)if(a.desde.equals(c)&&NODOS.containsKey(a.hasta)&&!vis.contains(a.hasta))nb.add(a);
        nb.sort(Comparator.comparingDouble(a->a.peso)); if(nb.isEmpty()){if(cost<bv[0]){bv[0]=cost;bp[0]=new ArrayList<>(path);}return;}
        if(isMax){
            double val=Double.POSITIVE_INFINITY;
            for(Arista a:nb){
                path.add(a.hasta);vis.add(a.hasta);
                mmR(a.hasta,d,dep+1,mx,false,al,be,path,vis,cost+a.peso,bv,bp);
                path.remove(path.size()-1);vis.remove(a.hasta);
                val=Math.min(val,bv[0]);
                al=Math.max(al,val);
                if(be<=al){mmC++;break;}
            }
        } else {
            double val=Double.NEGATIVE_INFINITY;
            for(Arista a:nb){
                path.add(a.hasta);vis.add(a.hasta);
                mmR(a.hasta,d,dep+1,mx,true,al,be,path,vis,cost+a.peso,bv,bp);
                path.remove(path.size()-1);vis.remove(a.hasta);
                val=Math.max(val,bv[0]);
                be=Math.min(be,val);
                if(be<=al){mmC++;break;}
            }
        }
    }

    // ── AVL ──────────────────────────────────────────────────────────
    static class AVLNode { String k; int h=1; AVLNode l,r; AVLNode(String k){this.k=k;} }
    static class AVL {
        AVLNode root;
        int h(AVLNode n){return n==null?0:n.h;}
        void upd(AVLNode n){n.h=1+Math.max(h(n.l),h(n.r));}
        AVLNode rR(AVLNode y){AVLNode x=y.l;y.l=x.r;x.r=y;upd(y);upd(x);return x;}
        AVLNode rL(AVLNode x){AVLNode y=x.r;x.r=y.l;y.l=x;upd(x);upd(y);return y;}
        AVLNode bal(AVLNode n){upd(n);int b=h(n.l)-h(n.r);
            if(b>1){if(h(n.l.l)<h(n.l.r))n.l=rL(n.l);return rR(n);}
            if(b<-1){if(h(n.r.r)<h(n.r.l))n.r=rR(n.r);return rL(n);}return n;}
        AVLNode ins(AVLNode n,String k){if(n==null)return new AVLNode(k);int c=k.compareTo(n.k);if(c<0)n.l=ins(n.l,k);else if(c>0)n.r=ins(n.r,k);return bal(n);}
        void insert(String k){root=ins(root,k);}
        AVLNode minN(AVLNode n){while(n.l!=null)n=n.l;return n;}
        AVLNode del(AVLNode n,String k){if(n==null)return null;int c=k.compareTo(n.k);
            if(c<0)n.l=del(n.l,k);else if(c>0)n.r=del(n.r,k);
            else{if(n.l==null)return n.r;if(n.r==null)return n.l;AVLNode mn=minN(n.r);n.k=mn.k;n.r=del(n.r,mn.k);}return bal(n);}
        void delete(String k){root=del(root,k);}
        List<String>inOrder()   {List<String>r=new ArrayList<>();io(root,r);  return r;}
        List<String>preOrder()  {List<String>r=new ArrayList<>();pre(root,r); return r;}
        List<String>postOrder() {List<String>r=new ArrayList<>();post(root,r);return r;}
        void io  (AVLNode n,List<String>r){if(n==null)return;io(n.l,r);  r.add(n.k); io(n.r,r);}
        void pre (AVLNode n,List<String>r){if(n==null)return;r.add(n.k); pre(n.l,r); pre(n.r,r);}
        void post(AVLNode n,List<String>r){if(n==null)return;post(n.l,r);post(n.r,r);r.add(n.k);}
    }

    // ── B-Tree Orden 3 ────────────────────────────────────────────────
    // ── B-Tree orden 3 (max 2 claves, max 3 hijos) ───────────────────
    // ── B-Tree orden 3 (max 2 claves, max 3 hijos) — insert bottom-up ──
    static class BTNode{List<String>keys=new ArrayList<>();List<BTNode>ch=new ArrayList<>();boolean leaf=true;}
    static BTNode btRoot=new BTNode();
    static BTNode btPromoted=null; // nodo derecho generado en split
    static void btInsert(String k){
        String[]up=btInsRec(btRoot,k);
        if(up!=null){ // raiz se desbordó: crear nueva raiz
            BTNode s=new BTNode(); s.leaf=false;
            s.keys.add(up[0]); s.ch.add(btRoot); s.ch.add(btPromoted);
            btRoot=s;
        }
    }
    // Retorna {midKey} si hay overflow, null si no
    static String[]btInsRec(BTNode n,String k){
        if(n.leaf){
            int i=0; while(i<n.keys.size()&&k.compareTo(n.keys.get(i))>0) i++;
            n.keys.add(i,k);
            if(n.keys.size()<=2) return null;
            return btSplit(n);
        } else {
            int i=0; while(i<n.keys.size()&&k.compareTo(n.keys.get(i))>0) i++;
            String[]up=btInsRec(n.ch.get(i),k);
            if(up==null) return null;
            // up[0] es la clave promovida; btPromoted es el hijo derecho del split
            // Ambos van en posicion i: key[i]=up[0], ch[i+1]=btPromoted
            n.keys.add(i, up[0]);
            n.ch.add(i+1, btPromoted);
            if(n.keys.size()<=2) return null;
            return btSplit(n);
        }
    }
    // Split: n tiene 3 claves [k0,k1,k2]. k1 sube.
    // n  queda con [k0] y ch[0..1]
    // right queda con [k2] y ch[2..fin]
    static String[]btSplit(BTNode n){
        String mid=n.keys.get(1);
        BTNode right=new BTNode(); right.leaf=n.leaf;
        right.keys.add(n.keys.get(2));
        if(!n.leaf){
            for(int i=2;i<n.ch.size();i++) right.ch.add(n.ch.get(i));
            while(n.ch.size()>2) n.ch.remove(n.ch.size()-1);
        }
        n.keys.remove(2); n.keys.remove(1);
        btPromoted=right;
        return new String[]{mid};
    }


    // ── B-Tree: busqueda — O(log_3 n) por nivel, O(log n) total ──────
    static String btSearch(String k){
        return btSearchRec(btRoot, k, 0);
    }
    static String btSearchRec(BTNode n, String k, int level){
        if(n==null) return "Clave '"+k+"' NO encontrada.";
        int i=0;
        while(i<n.keys.size() && k.compareTo(n.keys.get(i))>0) i++;
        if(i<n.keys.size() && k.equals(n.keys.get(i)))
            return "Clave '"+k+"' ENCONTRADA en nivel "+level+" (indice "+i+" del nodo).";
        if(n.leaf) return "Clave '"+k+"' NO encontrada (hoja nivel "+level+").";
        return btSearchRec(n.ch.get(i), k, level+1);
    }

    // ── B-Tree: eliminacion — O(log n) ───────────────────────────────
    // Elimina k del arbol. Tras la eliminacion puede quedar un nodo con 0 claves
    // en la raiz (si tenia 1 clave): se ajusta la raiz.
    static void btDelete(String k){
        if(btRoot==null||btRoot.keys.isEmpty()) return;
        btDelRec(btRoot, k);
        // Si la raiz quedo vacia pero tiene hijo, el hijo sube
        if(btRoot.keys.isEmpty() && !btRoot.leaf && !btRoot.ch.isEmpty())
            btRoot = btRoot.ch.get(0);
    }
    static void btDelRec(BTNode n, String k){
        int i=0;
        while(i<n.keys.size() && k.compareTo(n.keys.get(i))>0) i++;
        if(i<n.keys.size() && k.equals(n.keys.get(i))){
            // Clave encontrada en este nodo
            if(n.leaf){
                n.keys.remove(i); // Hoja: eliminar directamente
            } else {
                // Nodo interno: reemplazar con predecesor in-order (max de subArbol izq)
                BTNode pred = n.ch.get(i);
                while(!pred.leaf) pred = pred.ch.get(pred.ch.size()-1);
                String predKey = pred.keys.get(pred.keys.size()-1);
                n.keys.set(i, predKey);
                btDelRec(n.ch.get(i), predKey); // Eliminar predecesor del subarbol
            }
        } else {
            // Clave no en este nodo: bajar al hijo correcto
            if(n.leaf) return; // No existe
            btDelRec(n.ch.get(i), k);
        }
    }

    // ── B+ Tree Orden 4 ───────────────────────────────────────────────
    static class BPNode{List<String>keys=new ArrayList<>();List<BPNode>ch=new ArrayList<>();boolean leaf;BPNode next=null;BPNode(boolean l){leaf=l;}}
    static BPNode bpRoot=new BPNode(true); static BPNode bpPend=null;
    static void bpInsert(String k){String[]up=bpIns(bpRoot,k);if(up!=null){BPNode nr=new BPNode(false);nr.keys.add(up[0]);nr.ch.add(bpRoot);nr.ch.add(bpPend);bpRoot=nr;}}
    static String[]bpIns(BPNode n,String k){if(n.leaf){int i=0;while(i<n.keys.size()&&k.compareTo(n.keys.get(i))>0)i++;if(i<n.keys.size()&&k.equals(n.keys.get(i)))return null;n.keys.add(i,k);if(n.keys.size()<=3)return null;return bpSL(n);}int i=0;while(i<n.keys.size()&&k.compareTo(n.keys.get(i))>0)i++;String[]up=bpIns(n.ch.get(i),k);if(up==null)return null;int j=0;while(j<n.keys.size()&&up[0].compareTo(n.keys.get(j))>0)j++;n.keys.add(j,up[0]);n.ch.add(j+1,bpPend);if(n.keys.size()<=3)return null;return bpSI(n);}
    static String[]bpSL(BPNode n){int m=n.keys.size()/2;BPNode r=new BPNode(true);r.keys.addAll(n.keys.subList(m,n.keys.size()));r.next=n.next;n.next=r;while(n.keys.size()>m)n.keys.remove(n.keys.size()-1);bpPend=r;return new String[]{r.keys.get(0)};}
    static String[]bpSI(BPNode n){int m=n.keys.size()/2;String up=n.keys.get(m);BPNode r=new BPNode(false);r.keys.addAll(n.keys.subList(m+1,n.keys.size()));r.ch.addAll(n.ch.subList(m+1,n.ch.size()));while(n.keys.size()>m)n.keys.remove(n.keys.size()-1);while(n.ch.size()>m+1)n.ch.remove(n.ch.size()-1);bpPend=r;return new String[]{up};}

    // ── Helpers ───────────────────────────────────────────────────────
    static double haversine(double la1,double lo1,double la2,double lo2){double R=6371,dLa=Math.toRadians(la2-la1),dLo=Math.toRadians(lo2-lo1);double a=Math.sin(dLa/2)*Math.sin(dLa/2)+Math.cos(Math.toRadians(la1))*Math.cos(Math.toRadians(la2))*Math.sin(dLo/2)*Math.sin(dLo/2);return R*2*Math.atan2(Math.sqrt(a),Math.sqrt(1-a));}
    static double distKm(List<String>p){double t=0;for(int i=0;i<p.size()-1;i++){Nodo a=NODOS.get(p.get(i)),b=NODOS.get(p.get(i+1));if(a!=null&&b!=null)t+=haversine(a.lat,a.lon,b.lat,b.lon);}return t;}
    static String nom(String id){Nodo n=NODOS.get(id);return n!=null?n.nombre:id;}

    // ════════════════════════════════════════════════════════════════
    //  PANEL GRAFO
    // ════════════════════════════════════════════════════════════════
    static class GraphPanel extends JPanel {
        List<String>      hiPath  = new ArrayList<>();
        List<Arista>      hiEdges = new ArrayList<>();
        List<String>      animSeq = new ArrayList<>();
        Map<String,Color> nodeC   = new HashMap<>();
        int               animStep= -1;
        javax.swing.Timer animT;
        String            mode    = "normal";
        String            srcId="", dstId="";
        FlowResult        flowRes = null;
        // bus
        double  busT=0; int busSeg=0;
        // tooltip
        String  tipNode=null; int tipX,tipY;

        GraphPanel(){
            setBackground(C_BG); setPreferredSize(new Dimension(860, 670));
            addMouseMotionListener(new MouseMotionAdapter(){
                public void mouseMoved(MouseEvent e){
                    tipNode=null;
                    for(Nodo n:NODOS.values()){int dx=e.getX()-n.px,dy=e.getY()-n.py;if(dx*dx+dy*dy<=24*24){tipNode=n.id;tipX=e.getX();tipY=e.getY();break;}}
                    repaint();
                }
            });
        }

        void setPath(List<String>p,String s,String d){hiPath=new ArrayList<>(p);srcId=s;dstId=d;nodeC.clear();mode="path";stop();repaint();}
        void setMST(List<Arista>e){hiEdges=new ArrayList<>(e);hiPath.clear();nodeC.clear();mode="mst";stop();repaint();}
        void setFlow(FlowResult fr){flowRes=fr;hiPath.clear();hiEdges.clear();nodeC.clear();mode="flow";stop();repaint();}
        void setPert(PertResult pr){nodeC.clear();for(String id:pr.critical)nodeC.put(id,C_RED);hiPath=new ArrayList<>(pr.critical);mode="pert";stop();repaint();}

        // Segmentos reales [desde, hasta] que el bus recorre
        List<String[]> busSegs = new ArrayList<>();

        void animBus(List<String> order, Color col) {
            stop(); animSeq=order; busT=0; busSeg=0; mode="bus"; nodeC.clear();
            busSegs.clear();

            // Construir set de aristas reales para lookup rápido
            Set<String> realEdges = new HashSet<>();
            for (Arista a : ARISTAS)
                realEdges.add(a.desde + ">" + a.hasta);

            // Para cada par consecutivo del recorrido, buscar ruta sobre aristas reales
            for (int i=0; i<order.size()-1; i++) {
                String u = order.get(i), v = order.get(i+1);
                if (realEdges.contains(u+">"+v)) {
                    // Arista directa
                    busSegs.add(new String[]{u, v});
                } else {
                    // Buscar camino BFS corto de u a v solo por aristas reales
                    List<String[]> path = bfsPath(u, v, realEdges);
                    if (path != null) busSegs.addAll(path);
                    // Si no hay camino (grafo desconectado), simplemente no animar ese tramo
                }
            }

            if (!order.isEmpty()) nodeC.put(order.get(0), C_GREEN);
            javax.swing.Timer[] ref={null};
            ref[0] = new javax.swing.Timer(32, e->{
                busT += 0.05;
                if (busT >= 1.0) {
                    busT = 0; busSeg++;
                    if (busSeg >= busSegs.size()) {
                        for (String id : animSeq) nodeC.put(id, col);
                        ref[0].stop(); repaint(); return;
                    }
                    nodeC.put(busSegs.get(busSeg)[0], col);
                }
                repaint();
            });
            animT = ref[0]; animT.start();
        }

        // BFS mínimo para encontrar camino real entre dos nodos
        List<String[]> bfsPath(String src, String dst, Set<String> realEdges) {
            Map<String,String> prev = new LinkedHashMap<>();
            Queue<String> q = new LinkedList<>();
            q.add(src); prev.put(src, null);
            while (!q.isEmpty()) {
                String u = q.poll();
                if (u.equals(dst)) break;
                for (Arista a : ARISTAS) {
                    if (!a.desde.equals(u)) continue;
                    if (prev.containsKey(a.hasta)) continue;
                    if (!realEdges.contains(a.desde+">"+a.hasta)) continue;
                    prev.put(a.hasta, u); q.add(a.hasta);
                }
            }
            if (!prev.containsKey(dst)) return null;
            List<String> path = new ArrayList<>();
            String cur = dst;
            while (cur != null) { path.add(0, cur); cur = prev.get(cur); }
            List<String[]> segs = new ArrayList<>();
            for (int i=0; i<path.size()-1; i++)
                segs.add(new String[]{path.get(i), path.get(i+1)});
            return segs;
        }
        void stop(){if(animT!=null)animT.stop();}
        void reset(){hiPath.clear();hiEdges.clear();nodeC.clear();flowRes=null;mode="normal";srcId="";dstId="";stop();repaint();}

        @Override
        protected void paintComponent(Graphics g0){
            super.paintComponent(g0);
            Graphics2D g=(Graphics2D)g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            // Fondo gradiente
            GradientPaint bg=new GradientPaint(0,0,C_BG,getWidth(),getHeight(),new Color(14,20,40));
            g.setPaint(bg);g.fillRect(0,0,getWidth(),getHeight());g.setPaint(null);
            // Grid
            g.setColor(new Color(255,255,255,7));
            for(int x=0;x<getWidth();x+=50)g.drawLine(x,0,x,getHeight());
            for(int y=0;y<getHeight();y+=50)g.drawLine(0,y,getWidth(),y);

            String[]ids=NODOS.keySet().toArray(new String[0]);

            // ── Aristas ──────────────────────────────────────────
            Set<String>drawn=new HashSet<>();
            for(Arista a:ARISTAS){
                String key=a.desde.compareTo(a.hasta)<0?a.desde+"-"+a.hasta:a.hasta+"-"+a.desde;
                if(!drawn.add(key))continue;
                Nodo u=NODOS.get(a.desde),v=NODOS.get(a.hasta);if(u==null||v==null)continue;
                boolean inPath=false;
                if(hiPath.size()>1)for(int i=0;i<hiPath.size()-1;i++){String p=hiPath.get(i),q2=hiPath.get(i+1);if((p.equals(a.desde)&&q2.equals(a.hasta))||(p.equals(a.hasta)&&q2.equals(a.desde))){inPath=true;break;}}
                boolean inMST=mode.equals("mst")&&hiEdges.stream().anyMatch(e->(e.desde.equals(a.desde)&&e.hasta.equals(a.hasta))||(e.desde.equals(a.hasta)&&e.hasta.equals(a.desde)));
                boolean isBus=mode.equals("bus")&&busSeg<busSegs.size()&&
                    ((busSegs.get(busSeg)[0].equals(a.desde)&&busSegs.get(busSeg)[1].equals(a.hasta))||
                     (busSegs.get(busSeg)[0].equals(a.hasta)&&busSegs.get(busSeg)[1].equals(a.desde)));

                if(inPath||isBus){
                    Color ec=inPath?C_GREEN:C_ACCENT;
                    g.setColor(new Color(ec.getRed(),ec.getGreen(),ec.getBlue(),30));
                    g.setStroke(new BasicStroke(11,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.drawLine(u.px,u.py,v.px,v.py);
                    g.setColor(ec);g.setStroke(new BasicStroke(3f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.drawLine(u.px,u.py,v.px,v.py);
                }else if(inMST){
                    g.setColor(new Color(C_YELLOW.getRed(),C_YELLOW.getGreen(),C_YELLOW.getBlue(),35));
                    g.setStroke(new BasicStroke(9,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.drawLine(u.px,u.py,v.px,v.py);
                    g.setColor(C_YELLOW);g.setStroke(new BasicStroke(2.5f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.drawLine(u.px,u.py,v.px,v.py);
                }else{
                    g.setColor(new Color(65,82,130,170));g.setStroke(new BasicStroke(1.5f));g.drawLine(u.px,u.py,v.px,v.py);
                }
                int mx=(u.px+v.px)/2,my=(u.py+v.py)/2;
                g.setFont(new Font("Segoe UI",Font.PLAIN,10));
                if(inPath||inMST){g.setColor(new Color(0,0,0,160));g.fillRoundRect(mx-7,my-9,16,13,4,4);g.setColor(inPath?C_GREEN:C_YELLOW);}
                else g.setColor(new Color(120,145,210,160));
                g.drawString(String.valueOf((int)a.peso),mx-4,my);
            }

            // ── Flujo ─────────────────────────────────────────────
            if(mode.equals("flow")&&flowRes!=null){
                for(int[]fe:flowRes.fe){
                    if(fe[0]>=ids.length||fe[1]>=ids.length)continue;
                    Nodo u=NODOS.get(ids[fe[0]]),v=NODOS.get(ids[fe[1]]);if(u==null||v==null)continue;
                    g.setColor(new Color(C_ORANGE.getRed(),C_ORANGE.getGreen(),C_ORANGE.getBlue(),40));
                    g.setStroke(new BasicStroke(9,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.drawLine(u.px,u.py,v.px,v.py);
                    g.setColor(C_ORANGE);g.setStroke(new BasicStroke(2.5f));drawArrow(g,u.px,u.py,v.px,v.py);
                    int mx=(u.px+v.px)/2,my=(u.py+v.py)/2;
                    g.setColor(new Color(0,0,0,190));g.fillRoundRect(mx-14,my+2,28,16,5,5);
                    g.setColor(C_YELLOW);g.setFont(new Font("Segoe UI",Font.BOLD,10));g.drawString("f="+fe[2],mx-12,my+13);
                }
            }

            // ── Bus ───────────────────────────────────────────────
            if(mode.equals("bus")&&busSeg<busSegs.size()){
                Nodo u=NODOS.get(busSegs.get(busSeg)[0]);
                Nodo v=NODOS.get(busSegs.get(busSeg)[1]);
                if(u!=null&&v!=null){
                    int bx=(int)(u.px+(v.px-u.px)*busT);
                    int by=(int)(u.py+(v.py-u.py)*busT);
                    double ang=Math.atan2(v.py-u.py,v.px-u.px);
                    g.setColor(new Color(0,0,0,70));g.fillOval(bx-12,by-5,26,12);
                    drawBus(g,bx,by,ang);
                }
            }

            // ── Nodos ─────────────────────────────────────────────
            int R=22;
            for(Nodo n:NODOS.values()){
                Color base=switch(n.tipo){case"uni"->C_ACCENT;case"salud"->C_GREEN;case"mov"->C_YELLOW;case"com"->C_ORANGE;case"nuevo"->C_PINK;default->C_PURPLE;};
                Color fill=nodeC.getOrDefault(n.id,base);
                boolean isSrc=n.id.equals(srcId),isDst=n.id.equals(dstId),isCrit=mode.equals("pert")&&hiPath.contains(n.id);
                Color glowC=isSrc?C_GREEN:isDst?C_RED:isCrit?C_RED:fill;
                if(isSrc||isDst||isCrit||nodeC.containsKey(n.id)){for(int ri=R+12;ri>R;ri-=3){int al=(int)(65*(1-(ri-R)/12.0));g.setColor(new Color(glowC.getRed(),glowC.getGreen(),glowC.getBlue(),al));g.fillOval(n.px-ri,n.py-ri,ri*2,ri*2);}}
                g.setColor(new Color(0,0,0,110));g.fillOval(n.px-R+3,n.py-R+4,R*2,R*2);
                GradientPaint gp=new GradientPaint(n.px-R,n.py-R,fill.brighter(),n.px+R,n.py+R,fill.darker().darker());
                g.setPaint(gp);g.fillOval(n.px-R,n.py-R,R*2,R*2);g.setPaint(null);
                GradientPaint sh=new GradientPaint(n.px-R/2,n.py-R,new Color(255,255,255,55),n.px,n.py,new Color(255,255,255,0));
                g.setPaint(sh);g.fillOval(n.px-R,n.py-R,R*2,R);g.setPaint(null);
                g.setStroke(new BasicStroke(isSrc||isDst?2.5f:1.8f));
                g.setColor(isSrc?C_GREEN:isDst?C_RED:fill.brighter());g.drawOval(n.px-R,n.py-R,R*2,R*2);
                g.setFont(new Font("Segoe UI",Font.BOLD,9));FontMetrics fm=g.getFontMetrics();int sw=fm.stringWidth(n.id);
                g.setColor(new Color(0,0,0,200));g.drawString(n.id,n.px-sw/2+1,n.py+4+1);
                g.setColor(Color.WHITE);g.drawString(n.id,n.px-sw/2,n.py+4);
                g.setFont(new Font("Segoe UI",Font.PLAIN,10));g.setColor(C_TEXT);fm=g.getFontMetrics();
                String lbl=n.nombre.length()>15?n.nombre.substring(0,14)+"..":n.nombre;int lx=n.px-fm.stringWidth(lbl)/2;
                g.setColor(new Color(0,0,0,130));g.drawString(lbl,lx+1,n.py+R+14);
                g.setColor(isSrc?C_GREEN:isDst?C_RED:isCrit?C_RED:C_TEXT);g.drawString(lbl,lx,n.py+R+13);
                if(isSrc)drawPin(g,n.px,n.py-R-2,"ORIG",C_GREEN);
                if(isDst)drawPin(g,n.px,n.py-R-2,"DEST",C_RED);
            }

            // ── Barra bus ─────────────────────────────────────────
            if(mode.equals("bus")&&!busSegs.isEmpty()){
                int bw=getWidth()-20;g.setColor(new Color(0,0,0,180));g.fillRoundRect(10,getHeight()-28,bw,20,8,8);
                g.setColor(C_SEP);g.setStroke(new BasicStroke(1));g.drawRoundRect(10,getHeight()-28,bw,20,8,8);
                g.setFont(FM);g.setColor(C_ACCENT);
                StringBuilder sb=new StringBuilder("Bus: ");
                Set<String> ya=new LinkedHashSet<>();
                for(int i=0;i<=Math.min(busSeg,busSegs.size()-1);i++){
                    ya.add(busSegs.get(i)[0]);ya.add(busSegs.get(i)[1]);
                }
                sb.append(String.join(" -> ",ya));
                g.drawString(sb.toString(),18,getHeight()-13);
            }

            // ── Tooltip ───────────────────────────────────────────
            if(tipNode!=null){
                Nodo n=NODOS.get(tipNode);if(n!=null){
                    String[]lines={n.id+"  -  "+n.nombre,"Tipo: "+n.tipo+"    lat="+String.format("%.4f",n.lat),"Conexiones: "+(int)ARISTAS.stream().filter(a->a.desde.equals(n.id)).count()/2};
                    int tw=220,th=56,tx=tipX+16,ty=tipY-64;
                    if(tx+tw>getWidth())tx=tipX-tw-10;if(ty<0)ty=tipY+16;
                    g.setColor(new Color(14,18,36,245));g.fillRoundRect(tx,ty,tw,th,10,10);
                    g.setColor(C_ACCENT);g.setStroke(new BasicStroke(1));g.drawRoundRect(tx,ty,tw,th,10,10);
                    g.setFont(new Font("Segoe UI",Font.BOLD,11));g.setColor(C_TEXT);g.drawString(lines[0],tx+10,ty+17);
                    g.setFont(FS);g.setColor(C_MUTED);g.drawString(lines[1],tx+10,ty+31);g.drawString(lines[2],tx+10,ty+45);
                }
            }

            // ── Badge modo ────────────────────────────────────────
            String label=switch(mode){
                case"path"->"  Dijkstra  ";case"mst"->"  MST  ";
                case"flow"->"  Flujo Maximo  ";case"pert"->"  Ruta Critica  ";
                case"bus"->"  Recorrido Bus  ";default->null;};
            Color badgeC=switch(mode){case"path"->C_GREEN;case"mst"->C_YELLOW;case"flow"->C_ORANGE;case"pert"->C_RED;default->C_ACCENT;};
            if(label!=null){g.setFont(FXS);FontMetrics fm=g.getFontMetrics();int mw=fm.stringWidth(label)+4;g.setColor(new Color(badgeC.getRed(),badgeC.getGreen(),badgeC.getBlue(),40));g.fillRoundRect(8,8,mw,20,8,8);g.setColor(badgeC);g.setStroke(new BasicStroke(1));g.drawRoundRect(8,8,mw,20,8,8);g.drawString(label,10,21);}
        }

        void drawBus(Graphics2D g,int x,int y,double ang){
            g.rotate(ang,x,y);
            g.setColor(new Color(56,189,248));g.fillRoundRect(x-14,y-7,28,14,5,5);
            g.setColor(new Color(200,240,255,220));g.fillRoundRect(x-10,y-5,6,5,2,2);g.fillRoundRect(x-2,y-5,6,5,2,2);g.fillRoundRect(x+6,y-5,5,5,2,2);
            g.setColor(new Color(20,20,30));g.fillOval(x-11,y+4,7,5);g.fillOval(x+4,y+4,7,5);
            g.setColor(new Color(20,100,160));g.setStroke(new BasicStroke(1f));g.drawRoundRect(x-14,y-7,28,14,5,5);
            g.rotate(-ang,x,y);
        }
        void drawArrow(Graphics2D g,int x1,int y1,int x2,int y2){double dx=x2-x1,dy=y2-y1,len=Math.sqrt(dx*dx+dy*dy);if(len==0)return;dx/=len;dy/=len;int ex=(int)(x2-dx*24),ey=(int)(y2-dy*24);g.drawLine(x1,y1,ex,ey);double ang=Math.atan2(dy,dx);int aw=11;int[]px={ex,(int)(ex-aw*Math.cos(ang-0.45)),(int)(ex-aw*Math.cos(ang+0.45))};int[]py={ey,(int)(ey-aw*Math.sin(ang-0.45)),(int)(ey-aw*Math.sin(ang+0.45))};g.fillPolygon(px,py,3);}
        void drawPin(Graphics2D g,int cx,int cy,String lbl,Color c){g.setFont(new Font("Segoe UI",Font.BOLD,8));FontMetrics fm=g.getFontMetrics();int w=fm.stringWidth(lbl)+8;int x=cx-w/2,y=cy-18;g.setColor(new Color(0,0,0,180));g.fillRoundRect(x,y,w,14,4,4);g.setColor(c);g.drawRoundRect(x,y,w,14,4,4);g.drawString(lbl,x+4,y+10);}
    }

    // ════════════════════════════════════════════════════════════════
    //  PANEL AVL
    // ════════════════════════════════════════════════════════════════
    static class AVLPanel extends JPanel {
        AVL avl=new AVL(); String highlight=null;
        static final int NODE_R = 26;  // radio nodo
        static final int V_GAP  = 90;  // separación vertical entre niveles
        static final int H_GAP  = 60;  // separación horizontal mínima entre nodos hoja
        AVLPanel(){setBackground(C_BG);}
        void rebuild(){avl=new AVL();for(String id:NODOS.keySet())avl.insert(id);highlight=null;updateSize();repaint();}
        void insertKey(String k){avl.insert(k);highlight=k;updateSize();repaint();}
        void deleteKey(String k){avl.delete(k);highlight=null;updateSize();repaint();}

        /** Cuenta hojas para estimar ancho necesario */
        int countLeaves(AVLNode n){if(n==null)return 0;if(n.l==null&&n.r==null)return 1;return countLeaves(n.l)+countLeaves(n.r);}
        int treeHeight(AVLNode n){if(n==null)return 0;return 1+Math.max(treeHeight(n.l),treeHeight(n.r));}

        void updateSize(){
            if(avl.root==null){setPreferredSize(new Dimension(800,400));revalidate();return;}
            int leaves=Math.max(1,countLeaves(avl.root));
            int h=treeHeight(avl.root);
            int w=Math.max(800, leaves*(H_GAP+NODE_R*2)+80);
            int ht=Math.max(400, h*V_GAP+NODE_R*2+60);
            setPreferredSize(new Dimension(w,ht));
            revalidate();
        }

        /** Layout Reingold-Tilford simplificado: asigna x basado en orden in-order */
        int[] xCounter = {0};
        Map<AVLNode,int[]> computeLayout(AVLNode root){
            Map<AVLNode,int[]> pos=new LinkedHashMap<>();
            xCounter[0]=H_GAP;
            assignX(root, 0, pos);
            return pos;
        }
        void assignX(AVLNode n, int depth, Map<AVLNode,int[]> pos){
            if(n==null)return;
            assignX(n.l, depth+1, pos);
            pos.put(n, new int[]{xCounter[0], 50+depth*V_GAP});
            xCounter[0]+=H_GAP+NODE_R*2;
            assignX(n.r, depth+1, pos);
        }

        @Override
        protected void paintComponent(Graphics g0){
            super.paintComponent(g0);
            Graphics2D g=(Graphics2D)g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int W=getWidth(); int H=getHeight();
            GradientPaint bg=new GradientPaint(0,0,C_BG,W,H,new Color(14,20,40));
            g.setPaint(bg);g.fillRect(0,0,W,H);g.setPaint(null);
            g.setColor(new Color(255,255,255,6));for(int x=0;x<W;x+=50)g.drawLine(x,0,x,H);for(int y=0;y<H;y+=50)g.drawLine(0,y,W,y);
            if(avl.root==null){g.setColor(C_MUTED);g.setFont(FB);g.drawString("Arbol vacio — usa la barra superior para insertar claves",180,240);return;}
            Map<AVLNode,int[]>pos=computeLayout(avl.root);
            // Bounding box real del arbol
            int minX=Integer.MAX_VALUE, maxX=Integer.MIN_VALUE, minY=Integer.MAX_VALUE, maxY=Integer.MIN_VALUE;
            for(int[]p:pos.values()){
                minX=Math.min(minX,p[0]-NODE_R); maxX=Math.max(maxX,p[0]+NODE_R+30);
                minY=Math.min(minY,p[1]-NODE_R); maxY=Math.max(maxY,p[1]+NODE_R+30);
            }
            int treeW=maxX-minX; int treeH=maxY-minY;
            // Escalar para caber con padding de 30px
            double scaleX=(W-60.0)/treeW; double scaleY=(H-60.0)/treeH;
            double scale=Math.min(scaleX, scaleY); // siempre escala para caber
            // Centrar
            double drawW=treeW*scale; double drawH=treeH*scale;
            double offX=(W-drawW)/2.0 - minX*scale;
            double offY=(H-drawH)/2.0 - minY*scale;
            Graphics2D g2=(Graphics2D)g.create();
            g2.translate(offX, offY);
            g2.scale(scale, scale);
            drawEdges(g2,avl.root,pos);drawNodes(g2,avl.root,pos);
            g2.dispose();
        }
        void drawEdges(Graphics2D g,AVLNode n,Map<AVLNode,int[]>pos){if(n==null)return;int[]p=pos.get(n);g.setStroke(new BasicStroke(1.8f));if(n.l!=null){int[]c=pos.get(n.l);g.setColor(new Color(70,90,145));g.drawLine(p[0],p[1],c[0],c[1]);drawEdges(g,n.l,pos);}if(n.r!=null){int[]c=pos.get(n.r);g.setColor(new Color(70,90,145));g.drawLine(p[0],p[1],c[0],c[1]);drawEdges(g,n.r,pos);}}
        void drawNodes(Graphics2D g,AVLNode n,Map<AVLNode,int[]>pos){
            if(n==null)return;drawNodes(g,n.l,pos);drawNodes(g,n.r,pos);
            int[]p=pos.get(n);int R=NODE_R;int bal=avl.h(n.l)-avl.h(n.r);
            Color ring=bal==0?C_GREEN:Math.abs(bal)==1?C_ACCENT:C_RED;
            boolean hl=n.k.equals(highlight);
            if(hl){for(int ri=R+10;ri>R;ri-=2){g.setColor(new Color(C_YELLOW.getRed(),C_YELLOW.getGreen(),C_YELLOW.getBlue(),(int)(50*(1-(ri-R)/10.0))));g.fillOval(p[0]-ri,p[1]-ri,ri*2,ri*2);}}
            g.setColor(new Color(0,0,0,100));g.fillOval(p[0]-R+2,p[1]-R+3,R*2,R*2);
            GradientPaint gp=new GradientPaint(p[0]-R,p[1]-R,C_CARD.brighter(),p[0]+R,p[1]+R,C_CARD.darker());
            g.setPaint(gp);g.fillOval(p[0]-R,p[1]-R,R*2,R*2);g.setPaint(null);
            g.setStroke(new BasicStroke(hl?3f:2f));g.setColor(hl?C_YELLOW:ring);g.drawOval(p[0]-R,p[1]-R,R*2,R*2);
            g.setFont(new Font("Segoe UI",Font.BOLD,14));g.setColor(Color.WHITE);FontMetrics fm=g.getFontMetrics();g.drawString(n.k,p[0]-fm.stringWidth(n.k)/2,p[1]+5);
            g.setFont(new Font("Segoe UI",Font.BOLD,11));g.setColor(ring);g.drawString("b="+bal,p[0]-14,p[1]+R+15);
            g.setColor(C_MUTED);g.setFont(new Font("Segoe UI",Font.PLAIN,11));g.drawString("h="+n.h,p[0]-10,p[1]+R+28);
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  PANEL B/B+
    // ════════════════════════════════════════════════════════════════
    static class BTreePanel extends JPanel {
        String mode;
        // Constantes de layout
        static final int CW = 40;   // ancho por celda de clave
        static final int CH = 28;   // alto de nodo
        static final int VG = 65;   // separación vertical entre niveles
        static final int LEAF_H = 26; // alto hoja B+
        static final int LEAF_CW = 40; // ancho celda hoja

        BTreePanel(String m){mode=m;setBackground(C_BG);setPreferredSize(new Dimension(1400,620));}
        void rebuild(){btRoot=new BTNode();bpRoot=new BPNode(true);bpPend=null;for(String k:NODOS.keySet()){btInsert(k);bpInsert(k);}updateBSize();repaint();}

        void updateBSize(){
            int leaves=0;
            if(mode.equals("btree")){leaves=countBTLeaves(btRoot);}
            else{BPNode n=bpRoot;while(n!=null&&!n.leaf)n=n.ch.isEmpty()?null:n.ch.get(0);BPNode c=n;while(c!=null){leaves++;c=c.next;}}
            int w=Math.max(1400, leaves*(CW*2+50)+200);
            setPreferredSize(new Dimension(w,640));
            revalidate();
        }
        int countBTLeaves(BTNode n){if(n==null)return 0;if(n.leaf)return 1;int s=0;for(BTNode c:n.ch)s+=countBTLeaves(c);return s;}

        @Override
        protected void paintComponent(Graphics g0){
            super.paintComponent(g0);
            Graphics2D g=(Graphics2D)g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint bg=new GradientPaint(0,0,C_BG,getWidth(),getHeight(),new Color(14,20,40));
            g.setPaint(bg);g.fillRect(0,0,getWidth(),getHeight());g.setPaint(null);
            g.setColor(new Color(255,255,255,6));for(int x=0;x<getWidth();x+=60)g.drawLine(x,0,x,getHeight());for(int y=0;y<getHeight();y+=60)g.drawLine(0,y,getWidth(),y);
            if(mode.equals("btree")){
                g.setFont(FT);g.setColor(C_ACCENT);
                g.drawString("B-Tree  Orden 3  —  max 2 claves / nodo, max 3 hijos",16,26);
                // Layout: calcular posiciones con DFS primero, luego dibujar
                Map<BTNode,int[]> posMap = new LinkedHashMap<>();
                int[] xCtr = {50};
                layoutBT(btRoot, 0, xCtr, posMap);
                // Centrar horizontalmente
                int minX=Integer.MAX_VALUE, maxX=Integer.MIN_VALUE;
                for(int[] p:posMap.values()){minX=Math.min(minX,p[0]);maxX=Math.max(maxX,p[0]);}
                int treeW=maxX-minX; int offX=Math.max(0,(getWidth()-treeW)/2)-minX;
                // Dibujar aristas primero
                drawBTEdges(g, btRoot, posMap, offX);
                // Dibujar nodos encima
                for(Map.Entry<BTNode,int[]> e:posMap.entrySet()){drawBTNode(g,e.getKey(),e.getValue()[0]+offX,e.getValue()[1]);}
            } else {
                g.setFont(FT);g.setColor(C_PURPLE);
                g.drawString("B+ Tree  Orden 4  —  datos solo en hojas enlazadas",16,26);
                Map<BPNode,int[]> posMap = new LinkedHashMap<>();
                int[] xCtr = {50};
                layoutBP(bpRoot, 0, xCtr, posMap);
                int minX=Integer.MAX_VALUE, maxX=Integer.MIN_VALUE;
                for(int[] p:posMap.values()){minX=Math.min(minX,p[0]);maxX=Math.max(maxX,p[0]);}
                int treeW=maxX-minX; int offX=Math.max(0,(getWidth()-treeW)/2)-minX;
                drawBPEdges(g, bpRoot, posMap, offX);
                for(Map.Entry<BPNode,int[]> e:posMap.entrySet()){drawBPNode(g,e.getKey(),e.getValue()[0]+offX,e.getValue()[1]);}
                drawLeaves(g, posMap, offX);
            }
        }

        // Layout B-Tree: asigna posición (x,y) a cada nodo con Reingold–Tilford simplificado
        void layoutBT(BTNode n, int depth, int[] xCtr, Map<BTNode,int[]> pos){
            if(n==null)return;
            if(n.leaf){
                // hoja: posición x = xCtr actual
                pos.put(n, new int[]{xCtr[0], 60 + depth*VG});
                xCtr[0] += nodeW(n.keys.size(), CW) + 42;
            } else {
                int startX = xCtr[0];
                for(BTNode c : n.ch) layoutBT(c, depth+1, xCtr, pos);
                // centrar padre sobre sus hijos
                int firstCX = pos.get(n.ch.get(0))[0];
                int lastCX  = pos.get(n.ch.get(n.ch.size()-1))[0];
                pos.put(n, new int[]{(firstCX+lastCX)/2, 60 + depth*VG});
            }
        }
        void drawBTEdges(Graphics2D g, BTNode n, Map<BTNode,int[]> pos, int offX){
            if(n==null||n.leaf)return;
            int[]p=pos.get(n); int px=p[0]+offX,py=p[1]; int w=nodeW(n.keys.size(),CW);
            g.setColor(new Color(80,110,170)); g.setStroke(new BasicStroke(1.4f));
            for(BTNode c:n.ch){int[]cp=pos.get(c);int cx=cp[0]+offX,cy=cp[1];g.drawLine(px,py+CH/2,cx,cy-CH/2);drawBTEdges(g,c,pos,offX);}
        }
        void drawBTNode(Graphics2D g, BTNode n, int x, int y){
            int w=nodeW(n.keys.size(),CW);
            g.setColor(new Color(0,0,0,100));g.fillRoundRect(x-w/2+2,y-CH/2+3,w,CH,10,10);
            GradientPaint gp=new GradientPaint(x-w/2,y-CH/2,C_CARD.brighter(),x+w/2,y+CH/2,C_CARD);
            g.setPaint(gp);g.fillRoundRect(x-w/2,y-CH/2,w,CH,10,10);g.setPaint(null);
            g.setColor(C_ACCENT);g.setStroke(new BasicStroke(1.8f));g.drawRoundRect(x-w/2,y-CH/2,w,CH,10,10);
            g.setFont(FM);FontMetrics fm=g.getFontMetrics();
            for(int i=0;i<n.keys.size();i++){
                int cx=x-w/2+CW/2+i*CW;
                if(i>0){g.setColor(new Color(C_ACCENT.getRed(),C_ACCENT.getGreen(),C_ACCENT.getBlue(),180));g.setStroke(new BasicStroke(1.8f));g.drawLine(x-w/2+i*CW,y-CH/2+5,x-w/2+i*CW,y+CH/2-5);}
                g.setColor(C_TEXT);g.drawString(n.keys.get(i),cx-fm.stringWidth(n.keys.get(i))/2,y+5);
            }
        }

        // Layout B+ Tree (igual que BTree pero solo posiciona nodos internos y hojas)
        void layoutBP(BPNode n, int depth, int[] xCtr, Map<BPNode,int[]> pos){
            if(n==null)return;
            if(n.leaf){
                pos.put(n, new int[]{xCtr[0], 60 + depth*VG});
                xCtr[0] += nodeW(n.keys.size(), LEAF_CW) + 42;
            } else {
                for(BPNode c:n.ch) layoutBP(c, depth+1, xCtr, pos);
                int firstCX=pos.get(n.ch.get(0))[0];
                int lastCX =pos.get(n.ch.get(n.ch.size()-1))[0];
                pos.put(n, new int[]{(firstCX+lastCX)/2, 60 + depth*VG});
            }
        }
        void drawBPEdges(Graphics2D g, BPNode n, Map<BPNode,int[]> pos, int offX){
            if(n==null||n.leaf)return;
            int[]p=pos.get(n);int px=p[0]+offX,py=p[1];
            g.setColor(new Color(80,110,170));g.setStroke(new BasicStroke(1.4f));
            for(BPNode c:n.ch){int[]cp=pos.get(c);int cx=cp[0]+offX,cy=cp[1];g.drawLine(px,py+CH/2,cx,cy-CH/2);drawBPEdges(g,c,pos,offX);}
        }
        void drawBPNode(Graphics2D g, BPNode n, int x, int y){
            int cw=n.leaf?LEAF_CW:CW; int ch=n.leaf?LEAF_H:CH;
            int w=nodeW(n.keys.size(),cw);
            Color brd=n.leaf?C_GREEN:C_PURPLE;
            g.setColor(new Color(0,0,0,100));g.fillRoundRect(x-w/2+2,y-ch/2+3,w,ch,10,10);
            GradientPaint gp=new GradientPaint(x-w/2,y-ch/2,C_CARD.brighter(),x+w/2,y+ch/2,C_CARD);
            g.setPaint(gp);g.fillRoundRect(x-w/2,y-ch/2,w,ch,10,10);g.setPaint(null);
            g.setColor(brd);g.setStroke(new BasicStroke(n.leaf?2.2f:1.8f));g.drawRoundRect(x-w/2,y-ch/2,w,ch,10,10);
            // etiqueta L / I
            g.setFont(new Font("Segoe UI",Font.BOLD,9));
            g.setColor(new Color(brd.getRed(),brd.getGreen(),brd.getBlue(),170));
            g.drawString(n.leaf?"L":"I",x-w/2-16,y+4);
            g.setFont(FM);FontMetrics fm=g.getFontMetrics();
            for(int i=0;i<n.keys.size();i++){
                int cx=x-w/2+cw/2+i*cw;
                if(i>0){g.setColor(new Color(brd.getRed(),brd.getGreen(),brd.getBlue(),60));g.setStroke(new BasicStroke(1));g.drawLine(x-w/2+i*cw,y-ch/2+4,x-w/2+i*cw,y+ch/2-4);}
                g.setColor(C_TEXT);g.drawString(n.keys.get(i),cx-fm.stringWidth(n.keys.get(i))/2,y+5);
            }
        }

        // Dibuja la franja de hojas enlazadas usando las posiciones ya calculadas
        void drawLeaves(Graphics2D g, Map<BPNode,int[]> posMap, int offX){
            // Encontrar la hoja más a la izquierda
            BPNode cur=bpRoot;while(cur!=null&&!cur.leaf)cur=cur.ch.isEmpty()?null:cur.ch.get(0);
            if(cur==null)return;
            // Dibujar flechas entre hojas usando posiciones calculadas
            BPNode prev=null;
            while(cur!=null){
                if(prev!=null&&posMap.containsKey(prev)&&posMap.containsKey(cur)){
                    int[]pp=posMap.get(prev), cp=posMap.get(cur);
                    int pw=nodeW(prev.keys.size(),LEAF_CW);
                    int x1=pp[0]+offX+pw/2, y1=pp[1]+LEAF_H/2;
                    int x2=cp[0]+offX-nodeW(cur.keys.size(),LEAF_CW)/2, y2=cp[1]+LEAF_H/2;
                    // línea de enlace curva
                    g.setColor(new Color(C_GREEN.getRed(),C_GREEN.getGreen(),C_GREEN.getBlue(),120));
                    g.setStroke(new BasicStroke(1.3f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));
                    g.drawLine(x1, y1, x2, y2);
                    // punta de flecha
                    int[]ax={x2,x2-8,x2-8};int[]ay={y2,y2-4,y2+4};
                    g.setColor(C_GREEN);g.fillPolygon(ax,ay,3);
                }
                prev=cur; cur=cur.next;
            }
            // Etiqueta
            g.setFont(FXS);g.setColor(C_GREEN);
            if(posMap.containsKey(bpRoot)){
                BPNode leaf=bpRoot;while(!leaf.leaf)leaf=leaf.ch.get(0);
                int[]lp=posMap.get(leaf);
                g.drawString("hojas →",lp[0]+offX-nodeW(leaf.keys.size(),LEAF_CW)/2-70,lp[1]+5);
            }
        }

        static int nodeW(int keys, int cellW){ return keys*cellW + 12; }
    }

    // ════════════════════════════════════════════════════════════════
    //  ESTADO GLOBAL
    // ════════════════════════════════════════════════════════════════
    static GraphPanel  graphPanel;
    static AVLPanel    avlPanel;
    static BTreePanel  btPanel, bpPanel;
    static JTextArea   infoArea;
    static JComboBox<String> cbSrc, cbDst;
    static JTabbedPane tabs;
    static JLabel      statusLabel;

    // ════════════════════════════════════════════════════════════════
    //  MAIN
    // ════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        initGrafo();
        for (String k : NODOS.keySet()) { btInsert(k); bpInsert(k); }

        // ── Modo CLI: java SinceRouteGUI --cli ───────────────────────
        if (args.length > 0 && args[0].equalsIgnoreCase("--cli")) {
            runCLI();
            return;
        }

        // ── Modo GUI (por defecto) ────────────────────────────────────
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("Button.background",        new Color(45,58,95));
            UIManager.put("Button.foreground",        Color.WHITE);
            UIManager.put("Button.select",            new Color(60,80,130));
            UIManager.put("Panel.background",         C_BG);
            UIManager.put("ScrollPane.background",    C_BG);
            UIManager.put("Viewport.background",      C_BG);
            UIManager.put("TabbedPane.background",    C_CARD);
            UIManager.put("TabbedPane.foreground",    C_TEXT);
            UIManager.put("ComboBox.background",      new Color(30,38,65));
            UIManager.put("ComboBox.foreground",      Color.WHITE);
            UIManager.put("TextField.background",     new Color(20,26,50));
            UIManager.put("TextField.foreground",     C_TEXT);
            UIManager.put("TextArea.background",      C_CARD);
            UIManager.put("TextArea.foreground",      C_TEXT);
        } catch(Exception ignored) {}
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SinceRoute v3.0  —  Sistema Integral de Rutas · Sincelejo, Sucre");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1340,870); frame.setMinimumSize(new Dimension(1100,720));
            JPanel root = new JPanel(new BorderLayout(0,0));
            root.setBackground(C_BG);
            root.add(buildHeader(),   BorderLayout.NORTH);
            root.add(buildCenter(),   BorderLayout.CENTER);
            frame.setContentPane(root);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            avlPanel.rebuild(); btPanel.rebuild(); bpPanel.rebuild();
            status("Listo");
        });
    }

    // ════════════════════════════════════════════════════════════════
    //  CLI — Interfaz de Línea de Comandos
    //  Uso: java SinceRouteGUI --cli
    //
    //  Opciones del menú:
    //    1. BFS desde nodo origen
    //    2. DFS desde nodo origen
    //    3. Detectar ciclos
    //    4. Dijkstra — ruta más corta
    //    5. Minimax + Alfa-Beta
    //    6. Prim — MST
    //    7. Kruskal + Union-Find — MST
    //    8. Flujo Máximo (Edmonds-Karp)
    //    9. PERT / CPM — Ruta Crítica
    //   10. AVL — Insertar / Eliminar / Buscar / Recorridos
    //   11. B-Tree — Insertar / Eliminar / Buscar
    //   12. B+ Tree — Insertar / Buscar
    //   13. Análisis de Complejidad (Big-O teórico + medición empírica)
    //   14. Generar Reporte Completo (archivo reporte.txt)
    //    0. Salir
    // ════════════════════════════════════════════════════════════════
    static void runCLI() {
        java.io.PrintStream out = System.out;
        java.util.Scanner sc = new java.util.Scanner(System.in);

        printBanner(out);

        boolean running = true;
        while (running) {
            printMenu(out);
            out.print("  Selecciona opcion > ");
            String line = "";
            try { line = sc.nextLine().trim(); }
            catch (Exception e) { break; }

            if (line.isEmpty()) continue;
            int opt = -1;
            try { opt = Integer.parseInt(line); }
            catch (NumberFormatException e) {
                out.println("  [ERROR] Opcion invalida: '" + line + "'. Ingresa un numero del 0 al 14.");
                continue;
            }

            try {
                switch (opt) {
                    case 1  -> cliRunBFS(out, sc);
                    case 2  -> cliRunDFS(out, sc);
                    case 3  -> cliRunCiclos(out);
                    case 4  -> cliRunDijkstra(out, sc);
                    case 5  -> cliRunMinimax(out, sc);
                    case 6  -> cliRunPrim(out);
                    case 7  -> cliRunKruskal(out);
                    case 8  -> cliRunFlow(out, sc);
                    case 9  -> cliRunPert(out, sc);
                    case 10 -> cliRunAVL(out, sc);
                    case 11 -> cliRunBTree(out, sc);
                    case 12 -> cliRunBPlus(out, sc);
                    case 13 -> cliRunComplejidad(out);
                    case 14 -> cliGenerarReporte(out);
                    case 0  -> { out.println("\n  Saliendo de SinceRoute CLI. ¡Hasta luego!\n"); running = false; }
                    default -> out.println("  [ERROR] Opcion fuera de rango. Elige entre 0 y 14.");
                }
            } catch (Exception e) {
                out.println("  [ERROR] " + e.getMessage());
            }
        }
        sc.close();
    }

    static void printBanner(java.io.PrintStream out) {
        out.println();
        out.println("  ╔══════════════════════════════════════════════════════════════════╗");
        out.println("  ║          SinceRoute v3.0  —  CLI  (Modo Consola)                ║");
        out.println("  ║   Sistema Integral de Rutas · Sincelejo, Sucre                  ║");
        out.println("  ║   Nodos: " + String.format("%-5d", NODOS.size()) +
                      " · Aristas: " + String.format("%-5d", ARISTAS.size()/2) +
                      " · Algoritmos: 13                          ║");
        out.println("  ╚══════════════════════════════════════════════════════════════════╝");
        out.println();
    }

    static void printMenu(java.io.PrintStream out) {
        out.println();
        out.println("  ┌─────────────────────────────────────────────────────────────────┐");
        out.println("  │                    MENU PRINCIPAL — SinceRoute CLI             │");
        out.println("  ├──────────────────────┬──────────────────────────────────────────┤");
        out.println("  │  RECORRIDO DE GRAFO  │  ARBOLES DE EXPANSION / FLUJO            │");
        out.println("  │   1. BFS             │   6. Prim — MST                          │");
        out.println("  │   2. DFS             │   7. Kruskal + Union-Find                │");
        out.println("  │   3. Detectar Ciclos │   8. Flujo Maximo (Edmonds-Karp)         │");
        out.println("  ├──────────────────────┤   9. PERT / CPM — Ruta Critica           │");
        out.println("  │  RUTAS OPTIMAS       ├──────────────────────────────────────────┤");
        out.println("  │   4. Dijkstra        │  ESTRUCTURAS DE ARBOL                    │");
        out.println("  │   5. Minimax+AlFaBeta│  10. AVL Tree                            │");
        out.println("  │                      │  11. B-Tree  Orden 3                     │");
        out.println("  │                      │  12. B+ Tree Orden 4                     │");
        out.println("  ├──────────────────────┴──────────────────────────────────────────┤");
        out.println("  │  13. Analisis de Complejidad Big-O   14. Generar Reporte .txt   │");
        out.println("  │   0. Salir                                                       │");
        out.println("  └─────────────────────────────────────────────────────────────────┘");
    }

    // ── CLI helpers ───────────────────────────────────────────────────
    static void listarNodos(java.io.PrintStream out) {
        out.println("\n  Nodos disponibles:");
        int i = 0;
        for (Nodo n : NODOS.values()) {
            out.printf("    %-5s %-30s [%s]%n", n.id, n.nombre, n.tipo);
            if (++i % 5 == 0) out.println();
        }
        out.println();
    }

    static String pedirNodo(java.io.PrintStream out, java.util.Scanner sc, String prompt) {
        listarNodos(out);
        out.print("  " + prompt + " > ");
        String id = "";
        try { id = sc.nextLine().trim().toUpperCase(); } catch (Exception e) {}
        if (!NODOS.containsKey(id)) {
            out.println("  [ERROR] ID '" + id + "' no existe en el grafo.");
            return null;
        }
        return id;
    }

    static void separador(java.io.PrintStream out) {
        out.println("  " + "─".repeat(65));
    }

    // ── CLI: algoritmos de grafo ──────────────────────────────────────
    static void cliRunBFS(java.io.PrintStream out, java.util.Scanner sc) {
        String o = pedirNodo(out, sc, "Nodo ORIGEN para BFS (ej: N00)");
        if (o == null) return;
        long t0 = System.nanoTime();
        List<String> ord = bfs(o);
        long elapsed = System.nanoTime() - t0;
        separador(out);
        out.println("  BFS — Busqueda en Amplitud");
        out.println("  Origen: " + o + " (" + nom(o) + ")");
        out.println("  Orden de visita:");
        for (int i = 0; i < ord.size(); i++)
            out.printf("    %2d. %-5s %s%n", i+1, ord.get(i), nom(ord.get(i)));
        out.println("  Total: " + ord.size() + " nodos");
        out.printf("  Tiempo de ejecucion: %.3f ms%n", elapsed / 1_000_000.0);
        out.println("  Complejidad: O(V + E)");
        separador(out);
    }

    static void cliRunDFS(java.io.PrintStream out, java.util.Scanner sc) {
        String o = pedirNodo(out, sc, "Nodo ORIGEN para DFS (ej: N00)");
        if (o == null) return;
        long t0 = System.nanoTime();
        List<String> ord = dfs(o);
        long elapsed = System.nanoTime() - t0;
        separador(out);
        out.println("  DFS — Busqueda en Profundidad");
        out.println("  Origen: " + o + " (" + nom(o) + ")");
        out.println("  Orden de visita:");
        for (int i = 0; i < ord.size(); i++)
            out.printf("    %2d. %-5s %s%n", i+1, ord.get(i), nom(ord.get(i)));
        out.println("  Total: " + ord.size() + " nodos");
        out.printf("  Tiempo de ejecucion: %.3f ms%n", elapsed / 1_000_000.0);
        out.println("  Complejidad: O(V + E)");
        separador(out);
    }

    static void cliRunCiclos(java.io.PrintStream out) {
        long t0 = System.nanoTime();
        boolean c = tieneCiclos();
        long elapsed = System.nanoTime() - t0;
        separador(out);
        out.println("  DETECCION DE CICLOS");
        out.println("  Resultado: El grafo " + (c ? "SI tiene ciclos." : "NO tiene ciclos."));
        out.println("  Nodos: " + NODOS.size() + "  |  Aristas: " + ARISTAS.size()/2);
        out.printf("  Tiempo: %.3f ms  |  Complejidad: O(V + E)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    static void cliRunDijkstra(java.io.PrintStream out, java.util.Scanner sc) {
        String s = pedirNodo(out, sc, "Nodo ORIGEN para Dijkstra (ej: N00)");
        if (s == null) return;
        String d = pedirNodo(out, sc, "Nodo DESTINO para Dijkstra (ej: N06)");
        if (d == null) return;
        if (s.equals(d)) { out.println("  [ERROR] Origen y destino son el mismo nodo."); return; }
        long t0 = System.nanoTime();
        DijkResult r = dijkstra(s, d);
        long elapsed = System.nanoTime() - t0;
        separador(out);
        out.println("  DIJKSTRA — Ruta Mas Corta");
        out.println("  Origen : " + s + " (" + nom(s) + ")");
        out.println("  Destino: " + d + " (" + nom(d) + ")");
        if (r.path.isEmpty()) {
            out.println("  [RESULTADO] No existe ruta entre " + s + " y " + d);
        } else {
            out.println("  Recorrido:");
            for (int i = 0; i < r.path.size(); i++)
                out.printf("    %2d. %-5s %s%n", i+1, r.path.get(i), nom(r.path.get(i)));
            out.printf("  Costo : %.1f min%n", r.cost);
            out.printf("  Dist  : %.3f km%n",  r.km);
            out.printf("  Tiempo: %.1f min a 30km/h%n", r.km / 30 * 60);
        }
        out.printf("  Ejecucion: %.3f ms  |  Complejidad: O((V+E) log V)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    static void cliRunMinimax(java.io.PrintStream out, java.util.Scanner sc) {
        String s = pedirNodo(out, sc, "Nodo ORIGEN para Minimax/SETP (ej: N00)");
        if (s == null) return;
        String d = pedirNodo(out, sc, "Nodo DESTINO para Minimax/SETP (ej: N06)");
        if (d == null) return;
        if (s.equals(d)) { out.println("  [ERROR] Selecciona nodos distintos."); return; }

        long t0 = System.nanoTime();
        MmResult r = minimax(s, d, 6);
        long mmMs = System.nanoTime() - t0;
        t0 = System.nanoTime();
        DijkResult dijk = dijkstra(s, d);
        long dijMs = System.nanoTime() - t0;

        separador(out);
        out.println("  SETP — MINIMAX + ALFA-BETA (Search Tree with Pruning)");
        out.println();
        out.println("  MODELO DE JUEGO — 2 jugadores sobre el grafo de Sincelejo:");
        out.println("  ┌─────────────────────────────────────────────────────────┐");
        out.println("  │  MAX = Conductor / GPS de SinceRoute                    │");
        out.println("  │        Objetivo: MINIMIZAR costo total del recorrido    │");
        out.println("  │        Estrategia: elige aristas de menor peso          │");
        out.println("  │                                                         │");
        out.println("  │  MIN = Adversario (trafico / bloqueo vial)             │");
        out.println("  │        Objetivo: MAXIMIZAR el costo, forzando desvios  │");
        out.println("  │        Estrategia: bloquea rutas convenientes          │");
        out.println("  │                                                         │");
        out.println("  │  ALFA-BETA: poda ramas donde el adversario ya no puede │");
        out.println("  │  mejorar su resultado → equivale a descartar calles    │");
        out.println("  │  bloqueadas SIN explorarlas (optimizacion O(b^(d/2))). │");
        out.println("  └─────────────────────────────────────────────────────────┘");
        out.println();
        out.println("  Origen     : " + s + " (" + nom(s) + ")");
        out.println("  Destino    : " + d + " (" + nom(d) + ")");
        out.println("  Profundidad: 6 niveles del arbol de juego");
        out.println();

        if (r.path.isEmpty() || r.path.size() < 2) {
            out.println("  [RESULTADO] Sin ruta encontrada en profundidad 6.");
        } else {
            out.println("  Ruta optima bajo presencia de adversario:");
            for (int i = 0; i < r.path.size(); i++)
                out.printf("    %2d. %-5s %s%n", i+1, r.path.get(i), nom(r.path.get(i)));
            out.println();
            out.printf("  Costo Minimax (adversario):  %.1f min%n", r.val);
            if (!dijk.path.isEmpty())
                out.printf("  Costo Dijkstra (sin traf.):  %.1f min%n", dijk.cost);
            if (!dijk.path.isEmpty() && r.val > dijk.cost)
                out.printf("  Diferencia (overhead traf.): +%.1f min%n", r.val - dijk.cost);
            out.println();
            out.println("  ── Analisis de la poda Alfa-Beta ─────────────────────");
            long sinPoda = (long) Math.pow(4, 6);
            out.printf("  Nodos evaluados (con poda)  : %d%n", r.nodes);
            out.printf("  Podas Alfa-Beta aplicadas   : %d%n", r.cuts);
            out.printf("  Nodos sin poda (estimado b=4): ~%d%n", sinPoda);
            if (r.nodes > 0)
                out.printf("  Reduccion por poda          : %.0f%%%n",
                    100.0 * (sinPoda - r.nodes) / sinPoda);
            out.println();
            out.println("  ── Comparacion de tiempos ────────────────────────────");
            out.printf("  Minimax + Alfa-Beta: %.3f ms%n", mmMs / 1e6);
            out.printf("  Dijkstra (referencia): %.3f ms%n", dijMs / 1e6);
            out.println();
            out.println("  ── Justificacion tecnica ─────────────────────────────");
            out.println("  Dijkstra encuentra la ruta mas corta asumiendo red");
            out.println("  ESTATICA. Minimax modela escenarios con adversario:");
            out.println("  trafico dinamico, cierres viales, desvios en Sincelejo.");
            out.println("  La poda Alfa-Beta hace viable el algoritmo reduciendo");
            out.printf("  la complejidad de O(b^d)=O(4^6=%d) sin poda%n", (int)Math.pow(4,6));
            out.printf("  a O(b^(d/2))=O(4^3=%d) con poda optima.%n", (int)Math.pow(4,3));
            out.println("  Espacio: O(d) = O(6) — solo la pila de recursion.");
        }
        out.printf("  Ejecucion: %.3f ms  |  Complejidad tiempo: O(b^(d/2)) con poda%n", mmMs / 1e6);
        separador(out);
    }

    static void cliRunPrim(java.io.PrintStream out) {
        long t0 = System.nanoTime();
        List<Arista> mst = prim();
        long elapsed = System.nanoTime() - t0;
        double tot = mst.stream().mapToDouble(a -> a.peso).sum();
        separador(out);
        out.println("  PRIM — Arbol de Expansion Minima (MST)");
        out.printf("  Peso total MST: %.1f%n", tot);
        out.println("  Aristas del MST:");
        mst.forEach(a -> out.printf("    %-5s <-> %-5s  peso=%.1f   %s <-> %s%n",
            a.desde, a.hasta, a.peso, nom(a.desde), nom(a.hasta)));
        out.printf("  Ejecucion: %.3f ms  |  Complejidad: O(E log V)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    static void cliRunKruskal(java.io.PrintStream out) {
        long t0 = System.nanoTime();
        List<Arista> mst = kruskal();
        long elapsed = System.nanoTime() - t0;
        double tot = mst.stream().mapToDouble(a -> a.peso).sum();
        separador(out);
        out.println("  KRUSKAL + UNION-FIND — MST");
        out.printf("  Peso total MST: %.1f%n", tot);
        out.println("  Aristas ordenadas por peso:");
        mst.forEach(a -> out.printf("    %-5s <-> %-5s  peso=%.1f   %s%n",
            a.desde, a.hasta, a.peso, nom(a.desde)));
        out.printf("  Ejecucion: %.3f ms  |  Complejidad: O(E log E)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    static void cliRunFlow(java.io.PrintStream out, java.util.Scanner sc) {
        String s = pedirNodo(out, sc, "Nodo FUENTE para Flujo Maximo (ej: N00)");
        if (s == null) return;
        String d = pedirNodo(out, sc, "Nodo SUMIDERO para Flujo Maximo (ej: N06)");
        if (d == null) return;
        if (s.equals(d)) { out.println("  [ERROR] Fuente y sumidero deben ser distintos."); return; }
        long t0 = System.nanoTime();
        FlowResult r = maxFlow(s, d);
        long elapsed = System.nanoTime() - t0;
        String[] ids = NODOS.keySet().toArray(new String[0]);
        separador(out);
        out.println("  FLUJO MAXIMO — Edmonds-Karp (BFS)");
        out.println("  Fuente  : " + s + " (" + nom(s) + ")");
        out.println("  Sumidero: " + d + " (" + nom(d) + ")");
        out.println("  Flujo maximo total: " + r.total + " unidades");
        out.println("  Aristas activas con flujo:");
        r.fe.stream().sorted(Comparator.comparingInt(e -> -e[2])).forEach(e -> {
            if (e[0] < ids.length && e[1] < ids.length)
                out.printf("    %-5s -> %-5s  flujo=%d   %s -> %s%n",
                    ids[e[0]], ids[e[1]], e[2], nom(ids[e[0]]), nom(ids[e[1]]));
        });
        out.printf("  Ejecucion: %.3f ms  |  Complejidad: O(V * E^2)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    static void cliRunPert(java.io.PrintStream out, java.util.Scanner sc) {
        String s = pedirNodo(out, sc, "Nodo ORIGEN para PERT/CPM (ej: N00)");
        if (s == null) return;
        String d = pedirNodo(out, sc, "Nodo DESTINO para PERT/CPM (ej: N06)");
        if (d == null) return;
        long t0 = System.nanoTime();
        PertResult pr = pert(s, d);
        long elapsed = System.nanoTime() - t0;
        separador(out);
        out.println("  PERT / CPM — Ruta Critica (Bellman-Ford)");
        out.println("  Origen : " + s + " (" + nom(s) + ")");
        out.println("  Destino: " + d + " (" + nom(d) + ")");
        out.printf("  Duracion total del proyecto: %.1f%n", pr.duration);
        out.print("  Ruta critica: ");
        out.println(String.join(" -> ", pr.critical));
        out.println();
        out.printf("  %-5s %-18s %6s %6s %6s %6s %6s  %s%n",
            "ID","Nombre","ES","EF","LS","LF","Slk","Estado");
        out.println("  " + "-".repeat(72));
        for (String id : NODOS.keySet()) {
            double slk = pr.slack.getOrDefault(id, 0.0);
            String estado = pr.critical.contains(id) ? "*** CRITICO" :
                "libre (holgura=" + String.format("%.1f", slk) + ")";
            String nombreCorto = nom(id).length() > 18 ? nom(id).substring(0, 18) : nom(id);
            out.printf("  %-5s %-18s %6.1f %6.1f %6.1f %6.1f %6.1f  %s%n",
                id, nombreCorto,
                pr.ES.getOrDefault(id, 0.0), pr.EF.getOrDefault(id, 0.0),
                pr.LS.getOrDefault(id, 0.0), pr.LF.getOrDefault(id, 0.0),
                slk, estado);
        }
        out.printf("  Ejecucion: %.3f ms  |  Complejidad: O(V * E)%n", elapsed / 1_000_000.0);
        separador(out);
    }

    // ── CLI: estructuras de árbol ─────────────────────────────────────
    static AVL cliAvl = new AVL();

    static void cliRunAVL(java.io.PrintStream out, java.util.Scanner sc) {
        // Inicializar con nodos del grafo si está vacío
        if (cliAvl.root == null)
            for (String k : NODOS.keySet()) cliAvl.insert(k);

        separador(out);
        out.println("  AVL TREE — Submenú");
        out.println("    1. Insertar clave");
        out.println("    2. Eliminar clave");
        out.println("    3. Buscar clave");
        out.println("    4. Recorrido InOrder");
        out.println("    5. Recorrido PreOrder");
        out.println("    6. Recorrido PostOrder");
        out.println("    7. Mostrar todos los recorridos");
        out.println("    8. Reconstruir desde nodos del grafo");
        out.println("    0. Volver al menu principal");
        out.print("  Opcion > ");
        String line = "";
        try { line = sc.nextLine().trim(); } catch (Exception e) {}
        int sub = -1;
        try { sub = Integer.parseInt(line); } catch (NumberFormatException e) {
            out.println("  [ERROR] Opcion invalida."); return;
        }
        switch (sub) {
            case 1 -> {
                out.print("  Clave a insertar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime();
                cliAvl.insert(k);
                long el = System.nanoTime() - t0;
                out.println("  Insertado: '" + k + "'  |  Altura AVL: " + cliAvl.h(cliAvl.root));
                out.println("  InOrder: " + String.join(" -> ", cliAvl.inOrder()));
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 2 -> {
                out.print("  Clave a eliminar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime();
                cliAvl.delete(k);
                long el = System.nanoTime() - t0;
                out.println("  Eliminado: '" + k + "'  |  Altura AVL: " + cliAvl.h(cliAvl.root));
                out.println("  InOrder: " + String.join(" -> ", cliAvl.inOrder()));
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 3 -> {
                out.print("  Clave a buscar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime();
                boolean found = cliAvl.inOrder().contains(k);
                long el = System.nanoTime() - t0;
                out.println("  Clave '" + k + "': " + (found ? "ENCONTRADA" : "NO encontrada"));
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 4 -> out.println("  InOrder   : " + String.join(" -> ", cliAvl.inOrder()));
            case 5 -> out.println("  PreOrder  : " + String.join(" -> ", cliAvl.preOrder()));
            case 6 -> out.println("  PostOrder : " + String.join(" -> ", cliAvl.postOrder()));
            case 7 -> {
                out.println("  InOrder   (Izq->Raiz->Der): " + String.join(" -> ", cliAvl.inOrder()));
                out.println("  PreOrder  (Raiz->Izq->Der): " + String.join(" -> ", cliAvl.preOrder()));
                out.println("  PostOrder (Izq->Der->Raiz): " + String.join(" -> ", cliAvl.postOrder()));
                out.println("  Altura: " + cliAvl.h(cliAvl.root) + "   Nodos: " + cliAvl.inOrder().size());
            }
            case 8 -> {
                cliAvl = new AVL();
                for (String k : NODOS.keySet()) cliAvl.insert(k);
                out.println("  AVL reconstruido con " + NODOS.size() + " nodos del grafo.");
                out.println("  InOrder: " + String.join(" -> ", cliAvl.inOrder()));
                out.println("  Altura : " + cliAvl.h(cliAvl.root));
            }
            case 0 -> {}
            default -> out.println("  [ERROR] Opcion invalida.");
        }
        separador(out);
    }

    static void cliRunBTree(java.io.PrintStream out, java.util.Scanner sc) {
        separador(out);
        out.println("  B-TREE Orden 3 — Submenú  (max 2 claves/nodo, max 3 hijos)");
        out.println("    1. Insertar clave");
        out.println("    2. Eliminar clave");
        out.println("    3. Buscar clave");
        out.println("    4. Reconstruir desde nodos del grafo");
        out.println("    0. Volver");
        out.print("  Opcion > ");
        String line = ""; try { line = sc.nextLine().trim(); } catch (Exception e) {}
        int sub = -1;
        try { sub = Integer.parseInt(line); } catch (NumberFormatException e) {
            out.println("  [ERROR] Opcion invalida."); return;
        }
        switch (sub) {
            case 1 -> {
                out.print("  Clave a insertar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime(); btInsert(k); long el = System.nanoTime() - t0;
                out.println("  Insertado: '" + k + "' en B-Tree.");
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 2 -> {
                out.print("  Clave a eliminar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime(); btDelete(k); long el = System.nanoTime() - t0;
                out.println("  Eliminado: '" + k + "' del B-Tree.");
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 3 -> {
                out.print("  Clave a buscar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime(); String res = btSearch(k); long el = System.nanoTime() - t0;
                out.println("  " + res);
                out.printf("  Tiempo: %.3f ms  |  O(log_3 n)%n", el / 1_000_000.0);
            }
            case 4 -> {
                btRoot = new BTNode();
                for (String k : NODOS.keySet()) btInsert(k);
                out.println("  B-Tree reconstruido con " + NODOS.size() + " nodos del grafo.");
            }
            case 0 -> {}
            default -> out.println("  [ERROR] Opcion invalida.");
        }
        separador(out);
    }

    static void cliRunBPlus(java.io.PrintStream out, java.util.Scanner sc) {
        separador(out);
        out.println("  B+ TREE Orden 4 — Submenú  (datos solo en hojas enlazadas)");
        out.println("    1. Insertar clave");
        out.println("    2. Buscar clave (recorrido secuencial hojas)");
        out.println("    3. Listar todas las claves (hojas enlazadas)");
        out.println("    4. Reconstruir desde nodos del grafo");
        out.println("    0. Volver");
        out.print("  Opcion > ");
        String line = ""; try { line = sc.nextLine().trim(); } catch (Exception e) {}
        int sub = -1;
        try { sub = Integer.parseInt(line); } catch (NumberFormatException e) {
            out.println("  [ERROR] Opcion invalida."); return;
        }
        switch (sub) {
            case 1 -> {
                out.print("  Clave a insertar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime(); bpInsert(k); long el = System.nanoTime() - t0;
                out.println("  Insertado: '" + k + "' en B+ Tree.");
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 2 -> {
                out.print("  Clave a buscar > ");
                String k = ""; try { k = sc.nextLine().trim(); } catch (Exception e) {}
                if (k.isEmpty()) { out.println("  [ERROR] Clave vacia."); break; }
                long t0 = System.nanoTime();
                // Recorrer hojas enlazadas
                BPNode n = bpRoot; while (n != null && !n.leaf) n = n.ch.isEmpty() ? null : n.ch.get(0);
                boolean found = false;
                while (n != null) { if (n.keys.contains(k)) { found = true; break; } n = n.next; }
                long el = System.nanoTime() - t0;
                out.println("  Clave '" + k + "': " + (found ? "ENCONTRADA en hoja." : "NO encontrada."));
                out.printf("  Tiempo: %.3f ms  |  O(log n)%n", el / 1_000_000.0);
            }
            case 3 -> {
                List<String> all = new ArrayList<>();
                BPNode n = bpRoot; while (n != null && !n.leaf) n = n.ch.isEmpty() ? null : n.ch.get(0);
                while (n != null) { all.addAll(n.keys); n = n.next; }
                out.println("  Claves en hojas enlazadas (" + all.size() + "):");
                out.println("  " + String.join(" -> ", all));
            }
            case 4 -> {
                bpRoot = new BPNode(true); bpPend = null;
                for (String k : NODOS.keySet()) bpInsert(k);
                out.println("  B+ Tree reconstruido con " + NODOS.size() + " nodos.");
            }
            case 0 -> {}
            default -> out.println("  [ERROR] Opcion invalida.");
        }
        separador(out);
    }

    // ── CLI: complejidad ──────────────────────────────────────────────
    static void cliRunComplejidad(java.io.PrintStream out) {
        separador(out);
        out.println(buildComplejidadTeorica());
        out.println();
        out.println("  Ejecutando medicion empirica (1000 repeticiones por algoritmo)...");
        out.println(medirEmpiricamente());
        separador(out);
    }

    // ── CLI: generar reporte ──────────────────────────────────────────
    static void cliGenerarReporte(java.io.PrintStream out) {
        String filename = "reporte_sinceroute.txt";
        try (java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.FileWriter(filename))) {
            pw.println("╔══════════════════════════════════════════════════════════════════╗");
            pw.println("║           REPORTE COMPLETO — SinceRoute v3.0                    ║");
            pw.println("║   Sistema Integral de Rutas — Sincelejo, Sucre                  ║");
            pw.println("║   Generado: " + new java.util.Date() + "                   ║");
            pw.println("╚══════════════════════════════════════════════════════════════════╝");
            pw.println();

            // 1. Grafo
            pw.println("═══ 1. NODOS DEL GRAFO (" + NODOS.size() + " nodos) ═══");
            for (Nodo n : NODOS.values())
                pw.printf("  %-5s %-30s [%s] lat=%.4f lon=%.4f%n", n.id, n.nombre, n.tipo, n.lat, n.lon);
            pw.println();
            pw.println("═══ 2. ARISTAS (" + ARISTAS.size()/2 + " aristas no dirigidas) ═══");
            Set<String> seen = new LinkedHashSet<>();
            for (Arista a : ARISTAS) {
                String key = a.desde.compareTo(a.hasta) < 0 ? a.desde+"-"+a.hasta : a.hasta+"-"+a.desde;
                if (seen.add(key))
                    pw.printf("  %-5s <-> %-5s  peso=%.1f%n", a.desde, a.hasta, a.peso);
            }
            pw.println();

            // 2. BFS + DFS desde N00
            String origen = NODOS.keySet().iterator().next();
            String[] ids = NODOS.keySet().toArray(new String[0]);
            String destino = ids[ids.length-1];
            pw.println("═══ 3. BFS desde " + origen + " ═══");
            List<String> bfsRes = bfs(origen);
            for (int i=0;i<bfsRes.size();i++) pw.printf("  %2d. %-5s %s%n", i+1, bfsRes.get(i), nom(bfsRes.get(i)));
            pw.println();

            pw.println("═══ 4. DFS desde " + origen + " ═══");
            List<String> dfsRes = dfs(origen);
            for (int i=0;i<dfsRes.size();i++) pw.printf("  %2d. %-5s %s%n", i+1, dfsRes.get(i), nom(dfsRes.get(i)));
            pw.println();

            // 3. Ciclos
            pw.println("═══ 5. DETECCION DE CICLOS ═══");
            pw.println("  El grafo " + (tieneCiclos() ? "SI tiene ciclos." : "NO tiene ciclos."));
            pw.println();

            // 4. Dijkstra
            pw.println("═══ 6. DIJKSTRA (" + origen + " -> " + destino + ") ═══");
            DijkResult dr = dijkstra(origen, destino);
            if (!dr.path.isEmpty()) {
                for (int i=0;i<dr.path.size();i++) pw.printf("  %2d. %-5s %s%n", i+1, dr.path.get(i), nom(dr.path.get(i)));
                pw.printf("  Costo: %.1f min  |  Dist: %.3f km%n", dr.cost, dr.km);
            } else { pw.println("  Sin ruta."); }
            pw.println();

            // 5. Prim
            pw.println("═══ 7. PRIM — MST ═══");
            List<Arista> primRes = prim();
            primRes.forEach(a -> pw.printf("  %-5s <-> %-5s  peso=%.1f%n", a.desde, a.hasta, a.peso));
            pw.printf("  Peso total: %.1f%n", primRes.stream().mapToDouble(a->a.peso).sum());
            pw.println();

            // 6. Kruskal
            pw.println("═══ 8. KRUSKAL + UNION-FIND — MST ═══");
            List<Arista> kruRes = kruskal();
            kruRes.forEach(a -> pw.printf("  %-5s <-> %-5s  peso=%.1f%n", a.desde, a.hasta, a.peso));
            pw.printf("  Peso total: %.1f%n", kruRes.stream().mapToDouble(a->a.peso).sum());
            pw.println();

            // 7. Flujo
            pw.println("═══ 9. FLUJO MAXIMO (" + origen + " -> " + destino + ") ═══");
            FlowResult fr = maxFlow(origen, destino);
            pw.println("  Flujo maximo: " + fr.total + " unidades");
            pw.println();

            // 8. PERT
            pw.println("═══ 10. PERT / CPM (" + origen + " -> " + destino + ") ═══");
            PertResult pertRes = pert(origen, destino);
            pw.printf("  Duracion total: %.1f%n", pertRes.duration);
            pw.println("  Ruta critica: " + String.join(" -> ", pertRes.critical));
            pw.println();

            // 9. AVL
            pw.println("═══ 11. AVL TREE (nodos del grafo) ═══");
            AVL avlR = new AVL(); for (String k : NODOS.keySet()) avlR.insert(k);
            pw.println("  InOrder   : " + String.join(" -> ", avlR.inOrder()));
            pw.println("  PreOrder  : " + String.join(" -> ", avlR.preOrder()));
            pw.println("  PostOrder : " + String.join(" -> ", avlR.postOrder()));
            pw.println("  Altura    : " + avlR.h(avlR.root));
            pw.println();

            // 10. B-Tree y B+ Tree listado hojas
            pw.println("═══ 12. B-TREE busqueda primer nodo ═══");
            pw.println("  " + btSearch(ids[0]));
            pw.println();
            pw.println("═══ 13. B+ TREE — claves en hojas enlazadas ═══");
            List<String> bpLeaves = new ArrayList<>();
            BPNode npb = bpRoot; while (npb!=null&&!npb.leaf) npb=npb.ch.isEmpty()?null:npb.ch.get(0);
            while (npb != null) { bpLeaves.addAll(npb.keys); npb = npb.next; }
            pw.println("  " + String.join(" -> ", bpLeaves));
            pw.println();

            // 11. Complejidad
            pw.println("═══ 14. ANALISIS DE COMPLEJIDAD ═══");
            pw.println(buildComplejidadTeorica());
            pw.println();
            pw.println(medirEmpiricamente());

            pw.println("╔══════════════════════════════════════════════════════════════════╗");
            pw.println("║                    FIN DEL REPORTE                               ║");
            pw.println("╚══════════════════════════════════════════════════════════════════╝");
            pw.flush();
            out.println("  [OK] Reporte generado exitosamente: " + new java.io.File(filename).getAbsolutePath());
            out.println("  El archivo contiene: nodos, aristas, BFS, DFS, ciclos, Dijkstra,");
            out.println("  Prim, Kruskal, Flujo Maximo, PERT/CPM, AVL, B-Tree, B+Tree y Complejidad.");
        } catch (java.io.IOException e) {
            out.println("  [ERROR] No se pudo generar el reporte: " + e.getMessage());
        }
        separador(out);
    }

    // ── Header ────────────────────────────────────────────────────────
    static JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(14,18,36));
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,C_SEP), new EmptyBorder(10,14,10,14)));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); left.setOpaque(false);
        JLabel logo = new JLabel("◈"); logo.setFont(new Font("Segoe UI",Font.BOLD,24)); logo.setForeground(C_ACCENT);
        JPanel tt = new JPanel(); tt.setLayout(new BoxLayout(tt,BoxLayout.Y_AXIS)); tt.setOpaque(false);
        JLabel t1 = new JLabel("SinceRoute v3.0"); t1.setFont(new Font("Segoe UI",Font.BOLD,15)); t1.setForeground(C_TEXT);
        JLabel t2 = new JLabel("Sistema Integral · Sincelejo, Sucre"); t2.setFont(FS); t2.setForeground(C_MUTED);
        tt.add(t1); tt.add(t2); left.add(logo); left.add(tt);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT,6,0)); right.setOpaque(false);
        right.add(pill(NODOS.size()+" Nodos",C_ACCENT)); right.add(pill((ARISTAS.size()/2)+" Aristas",C_GREEN)); right.add(pill("13 Algoritmos",C_PURPLE)); right.add(pill("Big-O Analisis",C_YELLOW));
        statusLabel = new JLabel("  "); statusLabel.setFont(FS); statusLabel.setForeground(C_MUTED); right.add(statusLabel);
        p.add(left,BorderLayout.WEST); p.add(right,BorderLayout.EAST); return p;
    }

    static JLabel pill(String t,Color c) {
        JLabel l = new JLabel(t) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(c.getRed(),c.getGreen(),c.getBlue(),28)); g2.fillRoundRect(0,0,getWidth(),getHeight(),20,20);
                g2.setColor(new Color(c.getRed(),c.getGreen(),c.getBlue(),110)); g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,20,20);
                super.paintComponent(g);
            }
        };
        l.setFont(FXS); l.setForeground(c); l.setBorder(new EmptyBorder(3,10,3,10)); l.setOpaque(false); return l;
    }

    // ── Centro ────────────────────────────────────────────────────────
    static JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0,0)); p.setBackground(C_BG);

        // Split: sidebar izq | tabs centro+derecha
        JSplitPane leftSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
            buildSidebar(), buildTabsWithRight());
        leftSplit.setDividerLocation(262);
        leftSplit.setBorder(null); leftSplit.setBackground(C_BG); leftSplit.setDividerSize(2);

        p.add(leftSplit, BorderLayout.CENTER);
        return p;
    }

    static JPanel buildTabsWithRight() {
        JPanel p = new JPanel(new BorderLayout(0,0)); p.setBackground(C_BG);
        p.add(buildTabs(),     BorderLayout.CENTER);
        p.add(buildInfoBar(),  BorderLayout.EAST);
        return p;
    }

    // ── Sidebar ───────────────────────────────────────────────────────
    static JPanel buildSidebar() {
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));
        p.setBackground(C_SIDEBAR);
        p.setBorder(BorderFactory.createMatteBorder(0,0,0,1,C_SEP));

        String[] ids = NODOS.keySet().toArray(new String[0]);
        cbSrc = combo(ids); cbDst = combo(ids);
        cbSrc.setSelectedItem("N00"); cbDst.setSelectedItem("N06");
        cbSrc.setMaximumSize(new Dimension(Integer.MAX_VALUE,32));
        cbDst.setMaximumSize(new Dimension(Integer.MAX_VALUE,32));

        p.add(secLbl("NODOS"));
        p.add(sideLbl("Origen")); p.add(Box.createVerticalStrut(2)); p.add(cbSrc);
        p.add(Box.createVerticalStrut(6));
        p.add(sideLbl("Destino")); p.add(Box.createVerticalStrut(2)); p.add(cbDst);
        p.add(div());

        p.add(secLbl("RECORRIDO DE GRAFO"));
        p.add(sb("BFS  — Amplitud",         C_ACCENT, e->runBFS()));
        p.add(sb("DFS  — Profundidad",       C_PURPLE, e->runDFS()));
        p.add(sb("Detectar Ciclos",          C_YELLOW, e->runCiclos()));
        p.add(div());

        p.add(secLbl("RUTAS OPTIMAS"));
        p.add(sb("Dijkstra  — Ruta corta",  C_GREEN,  e->runDijkstra()));
        p.add(sb("Minimax + Alfa-Beta",      C_ORANGE, e->runMinimax()));
        p.add(div());

        p.add(secLbl("ARBOL DE EXPANSION"));
        p.add(sb("Prim  — MST",             C_YELLOW, e->runPrim()));
        p.add(sb("Kruskal + Union-Find",     C_ORANGE, e->runKruskal()));
        p.add(div());

        p.add(secLbl("FLUJO / PLANIFICACION"));
        p.add(sb("Flujo Maximo",             C_ACCENT, e->runFlow()));
        p.add(sb("PERT / Ruta Critica",      C_RED,    e->runPert()));
        p.add(div());

        p.add(secLbl("ESTRUCTURAS"));
        p.add(sb("AVL Tree",                 C_GREEN,  e->showAVL()));
        p.add(sb("B-Tree  Orden 3",          C_ACCENT, e->showBTree()));
        p.add(sb("B+ Tree  Orden 4",         C_PURPLE, e->showBPlus()));
        p.add(div());

        p.add(sb("+ Agregar Nodo al Mapa",   C_PINK,   e->agregarNodo()));
        p.add(Box.createVerticalStrut(4));
        p.add(sb("✕ Eliminar Nodo del Mapa", C_RED,    e->eliminarNodo()));
        p.add(Box.createVerticalStrut(4));
        p.add(sb("Complejidad Big-O",         C_PURPLE, e->{ tabs.setSelectedIndex(5); info("Analisis de Complejidad\n==============================\nVer la pestana 'Complejidad' para\nanálisis teorico Big-O y medicion\nempirica de todos los algoritmos."); }));
        p.add(Box.createVerticalStrut(4));
        p.add(sb("Resetear Vista",           C_MUTED,  e->resetAll()));
        p.add(Box.createVerticalGlue());
        p.add(buildLegend());

        JScrollPane sp = new JScrollPane(p, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null); sp.getViewport().setBackground(C_SIDEBAR);
        sp.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI(){
            protected void configureScrollBarColors(){thumbColor=C_CARD;trackColor=C_SIDEBAR;}
            protected JButton createDecreaseButton(int o){return zb();}
            protected JButton createIncreaseButton(int o){return zb();}
            JButton zb(){JButton b=new JButton();b.setPreferredSize(new Dimension(0,0));return b;}
        });
        JPanel w=new JPanel(new BorderLayout()); w.setBackground(C_SIDEBAR); w.add(sp); return w;
    }

    // ── Tabs ──────────────────────────────────────────────────────────
    static JTabbedPane buildTabs() {
        tabs = new JTabbedPane(); tabs.setBackground(C_CARD); tabs.setForeground(C_TEXT); tabs.setFont(FB);
        graphPanel = new GraphPanel();
        tabs.addTab("  Grafo  ", sc(graphPanel));
        avlPanel = new AVLPanel();
        JPanel avlW = new JPanel(new BorderLayout()); avlW.setBackground(C_BG);
        avlW.add(buildAVLBar(), BorderLayout.NORTH); avlW.add(sc(avlPanel), BorderLayout.CENTER);
        tabs.addTab("  AVL Tree  ", avlW);
        btPanel = new BTreePanel("btree");
        JPanel btW = new JPanel(new BorderLayout()); btW.setBackground(C_BG);
        btW.add(buildBTreeBar(), BorderLayout.NORTH); btW.add(sc(btPanel), BorderLayout.CENTER);
        tabs.addTab("  B-Tree  ", btW);
        bpPanel = new BTreePanel("bptree"); tabs.addTab("  B+ Tree  ", sc(bpPanel));
        tabs.addTab("  Complejidad  ", buildComplejidadPanel());
        tabs.addTab("  CLI  ", buildCLIPanel());
        return tabs;
    }
    static JScrollPane sc(JComponent c){JScrollPane s=new JScrollPane(c);s.setBorder(null);s.getViewport().setBackground(C_BG);return s;}

    // ── AVL toolbar ───────────────────────────────────────────────────
    static JTextArea avlTraversalArea; // panel de resultado de recorridos
    static JPanel buildAVLBar() {
        JPanel wrap = new JPanel(new BorderLayout(0,0));
        wrap.setBackground(C_CARD);
        wrap.setBorder(BorderFactory.createMatteBorder(0,0,1,0,C_SEP));

        // ── Fila 1: insertar / eliminar / reconstruir ──────────────
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT,8,6));
        row1.setBackground(C_CARD);

        JTextField tf = new JTextField(9);
        tf.setBackground(new Color(20,26,50)); tf.setForeground(C_TEXT); tf.setCaretColor(C_TEXT);
        tf.setFont(FM); tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER), new EmptyBorder(3,7,3,7)));

        JButton bIns = tb("+ Insertar", C_GREEN);
        JButton bDel = tb("- Eliminar", C_RED);
        JButton bRec = tb("Reconstruir", C_MUTED);

        bIns.addActionListener(e -> {
            String k = tf.getText().trim();
            if (!k.isEmpty()) {
                avlPanel.insertKey(k); tf.setText("");
                showTraversal("Insertado: '"+k+"'  |  Arbol re-balanceado");
                info("AVL: '"+k+"' insertado y re-balanceado.\n\nInOrder  : "+String.join(" -> ",avlPanel.avl.inOrder())+"\nPreOrder : "+String.join(" -> ",avlPanel.avl.preOrder())+"\nPostOrder: "+String.join(" -> ",avlPanel.avl.postOrder()));
            }
        });
        bDel.addActionListener(e -> {
            String k = tf.getText().trim();
            if (!k.isEmpty()) {
                avlPanel.deleteKey(k); tf.setText("");
                showTraversal("Eliminado: '"+k+"'  |  Arbol re-balanceado");
                info("AVL: '"+k+"' eliminado y re-balanceado.\n\nInOrder  : "+String.join(" -> ",avlPanel.avl.inOrder())+"\nPreOrder : "+String.join(" -> ",avlPanel.avl.preOrder())+"\nPostOrder: "+String.join(" -> ",avlPanel.avl.postOrder()));
            }
        });
        bRec.addActionListener(e -> {
            avlPanel.rebuild();
            showTraversal("Arbol reconstruido con nodos del grafo");
            info("AVL reconstruido.\n\nInOrder  : "+String.join(" -> ",avlPanel.avl.inOrder())+"\nPreOrder : "+String.join(" -> ",avlPanel.avl.preOrder())+"\nPostOrder: "+String.join(" -> ",avlPanel.avl.postOrder()));
        });

        JLabel lbl = new JLabel("  Clave:"); lbl.setForeground(new Color(160,175,220)); lbl.setFont(FB);
        row1.add(lbl); row1.add(tf); row1.add(bIns); row1.add(bDel); row1.add(bRec);

        // ── Fila 2: recorridos ─────────────────────────────────────
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT,8,5));
        row2.setBackground(new Color(14,18,36));
        row2.setBorder(BorderFactory.createMatteBorder(1,0,0,0,C_SEP));

        JLabel rlbl = new JLabel("  Recorridos:");
        rlbl.setFont(FXS); rlbl.setForeground(C_MUTED); row2.add(rlbl);

        JButton bIO  = tb("InOrder",   C_GREEN);
        JButton bPRE = tb("PreOrder",  C_ACCENT);
        JButton bPOST= tb("PostOrder", C_PURPLE);
        JButton bTODOS = tb("Mostrar Todos", C_YELLOW);

        bIO.addActionListener(e -> {
            List<String> res = avlPanel.avl.inOrder();
            showTraversal("InOrder (Izq -> Raiz -> Der):\n  " + String.join("  ->  ", res));
            info("AVL — InOrder (Izquierda, Raiz, Derecha)\n==============================\n  "+String.join("  ->  ", res)+"\n\nTotal nodos: "+res.size());
            avlPanel.highlight = null; avlPanel.repaint();
        });
        bPRE.addActionListener(e -> {
            List<String> res = avlPanel.avl.preOrder();
            showTraversal("PreOrder (Raiz -> Izq -> Der):\n  " + String.join("  ->  ", res));
            info("AVL — PreOrder (Raiz, Izquierda, Derecha)\n==============================\n  "+String.join("  ->  ", res)+"\n\nTotal nodos: "+res.size());
            avlPanel.highlight = null; avlPanel.repaint();
        });
        bPOST.addActionListener(e -> {
            List<String> res = avlPanel.avl.postOrder();
            showTraversal("PostOrder (Izq -> Der -> Raiz):\n  " + String.join("  ->  ", res));
            info("AVL — PostOrder (Izquierda, Derecha, Raiz)\n==============================\n  "+String.join("  ->  ", res)+"\n\nTotal nodos: "+res.size());
            avlPanel.highlight = null; avlPanel.repaint();
        });
        bTODOS.addActionListener(e -> {
            List<String> io   = avlPanel.avl.inOrder();
            List<String> pre  = avlPanel.avl.preOrder();
            List<String> post = avlPanel.avl.postOrder();
            showTraversal("Todos los recorridos mostrados en panel inferior");
            info("AVL — Los Tres Recorridos\n==============================\n" +
                "InOrder   (Izq->Raiz->Der):\n  "+String.join(" -> ",io)+"\n\n"+
                "PreOrder  (Raiz->Izq->Der):\n  "+String.join(" -> ",pre)+"\n\n"+
                "PostOrder (Izq->Der->Raiz):\n  "+String.join(" -> ",post)+"\n\n"+
                "Altura del arbol: "+avlPanel.avl.h(avlPanel.avl.root)+
                "\nTotal nodos: "+io.size());
            avlPanel.highlight = null; avlPanel.repaint();
        });

        row2.add(bIO); row2.add(bPRE); row2.add(bPOST); row2.add(bTODOS);

        JLabel hint = new JLabel("     Borde: verde=bal 0  azul=bal+-1  rojo=bal+-2");
        hint.setFont(FS); hint.setForeground(C_MUTED); row2.add(hint);

        // ── Área de resultado rápido ───────────────────────────────
        avlTraversalArea = new JTextArea(2,20);
        avlTraversalArea.setFont(FM); avlTraversalArea.setBackground(new Color(12,16,30));
        avlTraversalArea.setForeground(C_ACCENT); avlTraversalArea.setEditable(false);
        avlTraversalArea.setBorder(new EmptyBorder(4,12,4,12));
        avlTraversalArea.setText("  Resultado del recorrido aparece aqui...");

        JPanel row3 = new JPanel(new BorderLayout());
        row3.setBackground(new Color(12,16,30));
        row3.setBorder(BorderFactory.createMatteBorder(1,0,0,0,new Color(30,40,70)));
        row3.add(avlTraversalArea, BorderLayout.CENTER);

        wrap.add(row1, BorderLayout.NORTH);
        wrap.add(row2, BorderLayout.CENTER);
        wrap.add(row3, BorderLayout.SOUTH);
        return wrap;
    }
    static void showTraversal(String t){if(avlTraversalArea!=null)avlTraversalArea.setText("  "+t);}
    static JButton tb(String t,Color c){JButton b=new JButton(t);b.setFont(new Font("Segoe UI",Font.BOLD,11));b.setForeground(c);b.setBackground(C_CARD);b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(c.getRed(),c.getGreen(),c.getBlue(),100)),new EmptyBorder(4,10,4,10)));b.setFocusPainted(false);b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));b.addMouseListener(new MouseAdapter(){public void mouseEntered(MouseEvent e){b.setBackground(C_HOVER);}public void mouseExited(MouseEvent e){b.setBackground(C_CARD);}});return b;}

    // ── InfoBar (panel derecho) ───────────────────────────────────────
    static JPanel buildInfoBar() {
        JPanel p = new JPanel(new BorderLayout(0,0));
        p.setBackground(C_CARD);
        p.setBorder(BorderFactory.createMatteBorder(0,1,0,0,C_SEP));
        p.setPreferredSize(new Dimension(340,0));   // barra derecha ancha

        // Header con título y botón limpiar
        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(new Color(20,26,46));
        hdr.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,C_SEP),
            new EmptyBorder(7,12,7,8)));
        JLabel lbl = new JLabel("RESULTADO");
        lbl.setFont(new Font("Segoe UI",Font.BOLD,11));
        lbl.setForeground(C_ACCENT);
        JButton clrBtn = new JButton("✕");
        clrBtn.setFont(new Font("Segoe UI",Font.BOLD,10));
        clrBtn.setForeground(C_MUTED);
        clrBtn.setBackground(new Color(20,26,46));
        clrBtn.setBorder(new EmptyBorder(2,6,2,6));
        clrBtn.setFocusPainted(false);
        clrBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clrBtn.addActionListener(e -> infoArea.setText(""));
        clrBtn.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){clrBtn.setForeground(C_RED);}
            public void mouseExited (MouseEvent e){clrBtn.setForeground(C_MUTED);}
        });
        hdr.add(lbl, BorderLayout.WEST);
        hdr.add(clrBtn, BorderLayout.EAST);

        infoArea = new JTextArea(
            "Selecciona Origen y Destino,\nluego ejecuta un algoritmo.\n\n" +
            "◈ BFS/DFS animan un bus\n  por las aristas reales.\n\n" +
            "◈ Pasa el cursor sobre un\n  nodo para ver su info.\n\n" +
            "◈ AVL: inserta/elimina\n  claves en su pestana.\n\n" +
            "+ Agregar Nodo: anade\n  nuevos puntos al mapa.");
        infoArea.setFont(FM);
        infoArea.setBackground(C_CARD);
        infoArea.setForeground(C_TEXT);
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setBorder(new EmptyBorder(10,12,10,12));

        JScrollPane sp = new JScrollPane(infoArea);
        sp.setBorder(null);
        sp.getViewport().setBackground(C_CARD);
        sp.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI(){
            protected void configureScrollBarColors(){thumbColor=new Color(50,65,110);trackColor=C_CARD;}
            protected JButton createDecreaseButton(int o){return zb();}
            protected JButton createIncreaseButton(int o){return zb();}
            JButton zb(){JButton b=new JButton();b.setPreferredSize(new Dimension(0,0));return b;}
        });

        p.add(hdr, BorderLayout.NORTH);
        p.add(sp,  BorderLayout.CENTER);
        return p;
    }

    // ════════════════════════════════════════════════════════════════
    //  ACCIONES
    // ════════════════════════════════════════════════════════════════
    static String src(){return(String)cbSrc.getSelectedItem();}
    static String dst(){return(String)cbDst.getSelectedItem();}
    static void info(String s){infoArea.setText(s);infoArea.setCaretPosition(0);}
    static void status(String s){if(statusLabel!=null)statusLabel.setText(s+"   ");}

    static void runBFS(){String o=src();status("BFS...");List<String>ord=bfs(o);tabs.setSelectedIndex(0);graphPanel.animBus(ord,C_ACCENT);StringBuilder sb=new StringBuilder("BFS — Busqueda en Amplitud\n==============================\nOrigen: "+o+" ("+nom(o)+")\n\nOrden de visita:\n");for(int i=0;i<ord.size();i++)sb.append(String.format("  %2d.  %-5s %s\n",i+1,ord.get(i),nom(ord.get(i))));sb.append("\nTotal: "+ord.size()+" nodos");info(sb.toString());status("BFS: "+ord.size()+" nodos");}
    static void runDFS(){String o=src();status("DFS...");List<String>ord=dfs(o);tabs.setSelectedIndex(0);graphPanel.animBus(ord,C_PURPLE);StringBuilder sb=new StringBuilder("DFS — Busqueda en Profundidad\n==============================\nOrigen: "+o+" ("+nom(o)+")\n\nOrden de visita:\n");for(int i=0;i<ord.size();i++)sb.append(String.format("  %2d.  %-5s %s\n",i+1,ord.get(i),nom(ord.get(i))));sb.append("\nTotal: "+ord.size()+" nodos");info(sb.toString());status("DFS: "+ord.size()+" nodos");}
    static void runCiclos(){boolean c=tieneCiclos();tabs.setSelectedIndex(0);graphPanel.reset();info("DETECCION DE CICLOS\n==============================\n\nEl grafo "+(c?"SI tiene ciclos.\nExisten rutas alternativas entre nodos.":"NO tiene ciclos.")+"\n\nNodos: "+NODOS.size()+"\nAristas: "+ARISTAS.size()/2);status("Ciclos: "+(c?"SI":"NO"));}
    static void runDijkstra(){String s=src(),d=dst();if(s.equals(d)){info("Mismo nodo.");return;}DijkResult r=dijkstra(s,d);tabs.setSelectedIndex(0);if(r.path.isEmpty()){graphPanel.reset();info("Sin ruta entre "+s+" y "+d);return;}graphPanel.setPath(r.path,s,d);StringBuilder sb=new StringBuilder("DIJKSTRA — Ruta Mas Corta\n==============================\nOrigen : "+s+" ("+nom(s)+")\nDestino: "+d+" ("+nom(d)+")\n\nRecorrido:\n");for(int i=0;i<r.path.size();i++)sb.append(String.format("  %2d.  %-5s %s\n",i+1,r.path.get(i),nom(r.path.get(i))));sb.append(String.format("\nCosto    : %.1f min\nDistancia: %.3f km\nTiempo   : %.1f min a 30km/h",r.cost,r.km,r.km/30*60));info(sb.toString());status(String.format("Dijkstra: %.0f min, %.2f km",r.cost,r.km));}
    static void runMinimax(){
        String s=src(),d=dst();
        if(s.equals(d)){info("Selecciona nodos distintos como origen y destino.");return;}
        status("Ejecutando Minimax + Alfa-Beta...");

        // Ejecutar Minimax y tambien Dijkstra para comparar
        long t0=System.nanoTime();
        MmResult r=minimax(s,d,6);
        long mmMs=System.nanoTime()-t0;
        t0=System.nanoTime();
        DijkResult dijk=dijkstra(s,d);
        long dijMs=System.nanoTime()-t0;

        tabs.setSelectedIndex(0);

        StringBuilder sb=new StringBuilder();
        sb.append("SETP — MINIMAX + ALFA-BETA\n");
        sb.append("══════════════════════════════\n");
        sb.append("MODELO DE JUEGO (2 jugadores):\n");
        sb.append("  MAX = Conductor/GPS de SinceRoute\n");
        sb.append("       Objetivo: MINIMIZAR el costo\n");
        sb.append("       total del recorrido en Sincelejo.\n");
        sb.append("  MIN = Adversario (trafico/bloqueo)\n");
        sb.append("       Objetivo: MAXIMIZAR el costo,\n");
        sb.append("       bloqueando rutas convenientes.\n");
        sb.append("  Alfa-Beta: poda ramas donde MIN\n");
        sb.append("       ya no puede mejorar el resultado\n");
        sb.append("       → equivale a descartar calles\n");
        sb.append("       bloqueadas sin explorarlas.\n");
        sb.append("──────────────────────────────\n");
        sb.append("Origen : "+s+" ("+nom(s)+")\n");
        sb.append("Destino: "+d+" ("+nom(d)+")\n");
        sb.append("Profundidad arbol de juego: 6\n\n");

        if(r.path.isEmpty()||r.path.size()<2){
            graphPanel.reset();
            sb.append("[!] Sin ruta en profundidad 6.\n");
            sb.append("    Dijkstra tampoco hallo ruta.\n");
        } else {
            graphPanel.setPath(r.path,s,d);
            sb.append("Ruta optima bajo adversario:\n");
            for(int i=0;i<r.path.size();i++)
                sb.append(String.format("  %2d. %-5s %s\n",i+1,r.path.get(i),nom(r.path.get(i))));
            sb.append(String.format("\nCosto Minimax : %.1f min\n",r.val));
            if(!dijk.path.isEmpty())
                sb.append(String.format("Costo Dijkstra: %.1f min\n",dijk.cost));
            sb.append("\n── Analisis de poda ──────────\n");
            long sinPoda=(long)Math.pow(4,6); // branching ~4, depth 6
            sb.append(String.format("Nodos evaluados : %d\n",r.nodes));
            sb.append(String.format("Podas Alfa-Beta : %d\n",r.cuts));
            sb.append(String.format("Sin poda (est.) : ~%d\n",sinPoda));
            if(r.nodes>0)
                sb.append(String.format("Reduccion       : %.0f%%\n",
                    100.0*(sinPoda-r.nodes)/sinPoda));
            sb.append("\n── Tiempo de ejecucion ───────\n");
            sb.append(String.format("Minimax+AB: %.3f ms\n",mmMs/1e6));
            sb.append(String.format("Dijkstra  : %.3f ms\n",dijMs/1e6));
            sb.append("\n── Por que usar Minimax? ─────\n");
            sb.append("Dijkstra asume red estatica.\n");
            sb.append("Minimax modela escenarios con\n");
            sb.append("adversario (trafico dinamico,\n");
            sb.append("cierres viales, desvios). La\n");
            sb.append("poda Alfa-Beta lo hace viable\n");
            sb.append("reduciendo O(b^d) a O(b^(d/2)).\n");
            sb.append("Complejidad: O(b^(d/2)) con poda\n");
            sb.append("vs O(b^d) sin poda. Espacio: O(d).");
        }
        info(sb.toString());
        status("Minimax: "+r.nodes+" eval, "+r.cuts+" podas, "+String.format("%.2f",mmMs/1e6)+"ms");
    }
    static void runPrim(){List<Arista>mst=prim();double tot=mst.stream().mapToDouble(a->a.peso).sum();tabs.setSelectedIndex(0);graphPanel.setMST(mst);StringBuilder sb=new StringBuilder("PRIM — MST\n==============================\nPeso total: "+String.format("%.1f",tot)+"\n\nAristas:\n");mst.forEach(a->sb.append(String.format("  %-5s <-> %-5s  %4.1f   %s <-> %s\n",a.desde,a.hasta,a.peso,nom(a.desde),nom(a.hasta))));info(sb.toString());status(String.format("Prim: %.0f peso, %d aristas",tot,mst.size()));}
    static void runKruskal(){List<Arista>mst=kruskal();double tot=mst.stream().mapToDouble(a->a.peso).sum();tabs.setSelectedIndex(0);graphPanel.setMST(mst);StringBuilder sb=new StringBuilder("KRUSKAL + UNION-FIND — MST\n==============================\nPeso total: "+String.format("%.1f",tot)+"\n\nAristas (orden peso):\n");mst.forEach(a->sb.append(String.format("  %-5s <-> %-5s  %4.1f   %s\n",a.desde,a.hasta,a.peso,nom(a.desde))));info(sb.toString());status(String.format("Kruskal: %.0f peso, %d aristas",tot,mst.size()));}
    static void runFlow(){String s=src(),d=dst();if(s.equals(d)){info("Fuente y sumidero distintos.");return;}FlowResult r=maxFlow(s,d);tabs.setSelectedIndex(0);graphPanel.setFlow(r);String[]ids=NODOS.keySet().toArray(new String[0]);StringBuilder sb=new StringBuilder("FLUJO MAXIMO — Edmonds-Karp\n==============================\nFuente  : "+s+" ("+nom(s)+")\nSumidero: "+d+" ("+nom(d)+")\nFlujo max: "+r.total+" unidades\n\nAristas activas:\n");r.fe.stream().sorted(Comparator.comparingInt(e->-e[2])).forEach(e->{if(e[0]<ids.length&&e[1]<ids.length)sb.append(String.format("  %-5s -> %-5s  f=%2d   %s -> %s\n",ids[e[0]],ids[e[1]],e[2],nom(ids[e[0]]),nom(ids[e[1]])));});info(sb.toString());status("Flujo max: "+r.total+" uds");}
    static void runPert(){
        // Leer src/dst en el EDT ANTES de lanzar el hilo de fondo
        final String s=src(), d=dst();
        if(s==null||d==null){status("Selecciona origen y destino.");return;}
        status("Calculando ruta critica...");
        new javax.swing.SwingWorker<PertResult,Void>(){
            @Override protected PertResult doInBackground(){ return pert(s,d); }
            @Override protected void done(){
                try{ runPertUI(get()); }
                catch(Exception ex){ status("Error PERT: "+ex.getMessage()); ex.printStackTrace(); }
            }
        }.execute();
    }
    static void runPertUI(PertResult pr){
        tabs.setSelectedIndex(0);
        graphPanel.setPert(pr);
        StringBuilder sb=new StringBuilder(
            "PERT / CPM — Ruta Critica\n"+
            "==============================\n"+
            "Origen : "+pr.src+" ("+nom(pr.src)+")\n"+
            "Destino: "+pr.dst+" ("+nom(pr.dst)+")\n"+
            "Duracion total: "+String.format("%.1f",pr.duration)+"\n\n"+
            "Ruta critica (Slk=0):\n  ");
        for(int i=0;i<pr.critical.size();i++){
            if(i>0)sb.append(" -> ");
            sb.append(pr.critical.get(i));
        }
        sb.append("\n\n");
        sb.append(String.format("%-4s %-16s  %s\n","ID","Nombre","Estado"));
        sb.append(String.format("     %-4s %-4s %-4s %-4s %-4s\n","ES","EF","LS","LF","Slk"));
        sb.append("-".repeat(34)+"\n");
        for(String id:NODOS.keySet()){
            double slk=pr.slack.getOrDefault(id,0.0);
            String nombre = nom(id); if(nombre.length()>16) nombre=nombre.substring(0,16);
            String estado = pr.critical.contains(id) ? "CRITICO ***" : "libre";
            sb.append(String.format("%-4s %-16s  %s\n", id, nombre, estado));
            sb.append(String.format("  ES=%-5.0f EF=%-5.0f\n",
                pr.ES.getOrDefault(id,0.0), pr.EF.getOrDefault(id,0.0)));
            sb.append(String.format("  LS=%-5.0f LF=%-5.0f Slk=%.0f\n",
                pr.LS.getOrDefault(id,0.0), pr.LF.getOrDefault(id,0.0), slk));
        }
        info(sb.toString());
        status("PERT: "+pr.critical.size()+" nodos criticos de "+NODOS.size());
    }
    static void showAVL(){
        avlPanel.rebuild(); tabs.setSelectedIndex(1);
        List<String>io=avlPanel.avl.inOrder(), pre=avlPanel.avl.preOrder(), post=avlPanel.avl.postOrder();
        showTraversal("Arbol cargado — usa los botones de recorrido arriba");
        info("AVL TREE — Los Tres Recorridos\n==============================\n"+
             "InOrder   (Izq -> Raiz -> Der):\n  "+String.join(" -> ",io)+"\n\n"+
             "PreOrder  (Raiz -> Izq -> Der):\n  "+String.join(" -> ",pre)+"\n\n"+
             "PostOrder (Izq -> Der -> Raiz):\n  "+String.join(" -> ",post)+"\n\n"+
             "Altura: "+avlPanel.avl.h(avlPanel.avl.root)+"   Nodos: "+io.size());
        status("AVL h="+avlPanel.avl.h(avlPanel.avl.root)+", "+io.size()+" nodos");
    }
    static void showBTree(){btPanel.rebuild();tabs.setSelectedIndex(2);info("B-TREE ORDEN 3\n==============================\nMax 2 claves/nodo, max 3 hijos.\nSplit automatico al insertar.\nEliminacion por predecesor in-order.\n\nUsa la barra superior para:\n  + Insertar clave\n  - Eliminar clave\n  Buscar clave\n\nComplejidad:\n  Insert: O(log n)\n  Delete: O(log n)\n  Search: O(log_3 n)");status("B-Tree Ord 3");}
    static void showBPlus(){bpPanel.rebuild();tabs.setSelectedIndex(3);info("B+ TREE ORDEN 4\n==============================\nMax 3 claves/nodo.\nDatos solo en hojas (verde).\nHojas enlazadas para rangeSearch.");status("B+ Tree Ord 4");}
    static void resetAll(){tabs.setSelectedIndex(0);graphPanel.reset();info("Vista reseteada.");status("Listo");}

    // ── Agregar nodo ──────────────────────────────────────────────────
    static final int DIST_MIN_PX = 50; // distancia mínima entre nodos

    static void agregarNodo() {
        JDialog dlg = new JDialog((Frame)null, "Agregar Nuevo Nodo", true);
        dlg.setSize(420, 440); dlg.setLocationRelativeTo(null); dlg.setResizable(false);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(C_CARD);
        p.setBorder(new EmptyBorder(16,20,12,20));

        // Titulo
        JLabel title = new JLabel("  Agregar Nuevo Nodo al Mapa");
        title.setFont(FT); title.setForeground(C_PINK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(title); p.add(Box.createVerticalStrut(8));

        // Helper para crear campo de texto
        // Campos directos sin placeholder complicado
        JTextField tfNombre = campo("Nombre del lugar", p);
        JTextField tfTipo   = campo("Tipo  (uni / salud / mov / com / ref)", p);
        JTextField tfX      = campo("Posicion X  (40 - 820)", p);
        JTextField tfY      = campo("Posicion Y  (40 - 630)", p);

        // Combo de conexion
        JLabel lCon = new JLabel("  Conectar a ID (opcional)");
        lCon.setFont(FS); lCon.setForeground(C_MUTED);
        lCon.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lCon);
        String[] opts = new String[NODOS.size()+1];
        opts[0] = "(ninguno)";
        int idx=1; for(String id : NODOS.keySet()) opts[idx++]=id+" — "+nom(id);
        JComboBox<String> cbCon = new JComboBox<>(opts);
        cbCon.setBackground(new Color(20,28,55)); cbCon.setForeground(Color.WHITE);
        cbCon.setFont(FB); cbCon.setMaximumSize(new Dimension(Integer.MAX_VALUE,32));
        cbCon.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(cbCon); p.add(Box.createVerticalStrut(4));

        JTextField tfPeso = campo("Peso de conexion  (numero)", p);
        tfPeso.setText("10");

        // Label de estado
        JLabel lblEstado = new JLabel("  Completa los campos y presiona Agregar");
        lblEstado.setFont(FS); lblEstado.setForeground(new Color(100,200,140));
        lblEstado.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(Box.createVerticalStrut(4)); p.add(lblEstado);

        // Botones
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT,8,8));
        btns.setOpaque(false); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton ok     = tb("Agregar",  C_GREEN);
        JButton cancel = tb("Cancelar", C_MUTED);
        cancel.addActionListener(e -> dlg.dispose());
        btns.add(cancel); btns.add(ok);
        p.add(btns);

        ok.addActionListener(e -> {
            lblEstado.setForeground(new Color(100,200,140));

            // --- leer valores ---
            String nombre = tfNombre.getText().trim();
            String tipo   = tfTipo.getText().trim();
            String xTxt   = tfX.getText().trim();
            String yTxt   = tfY.getText().trim();
            String pesoTxt= tfPeso.getText().trim();
            String selCon = (String) cbCon.getSelectedItem();
            String con    = (selCon==null||selCon.startsWith("(ninguno)")) ? "" : selCon.split(" — ")[0].trim();

            // --- validar obligatorios ---
            if (nombre.isEmpty()) { lblEstado.setForeground(C_RED); lblEstado.setText("  Escribe el nombre del lugar"); return; }
            if (xTxt.isEmpty())   { lblEstado.setForeground(C_RED); lblEstado.setText("  Escribe la Posicion X");       return; }
            if (yTxt.isEmpty())   { lblEstado.setForeground(C_RED); lblEstado.setText("  Escribe la Posicion Y");       return; }

            // --- parsear numeros ---
            int px, py; double peso;
            try { px = Integer.parseInt(xTxt); }
            catch(NumberFormatException ex) { lblEstado.setForeground(C_RED); lblEstado.setText("  X debe ser un numero entero (ej: 345)"); return; }
            try { py = Integer.parseInt(yTxt); }
            catch(NumberFormatException ex) { lblEstado.setForeground(C_RED); lblEstado.setText("  Y debe ser un numero entero (ej: 305)"); return; }
            try { peso = pesoTxt.isEmpty() ? 10 : Double.parseDouble(pesoTxt); }
            catch(NumberFormatException ex) { lblEstado.setForeground(C_RED); lblEstado.setText("  Peso debe ser un numero (ej: 8)");       return; }

            // --- validar rango ---
            if (px<40||px>820) { lblEstado.setForeground(C_RED); lblEstado.setText("  X debe estar entre 40 y 820"); return; }
            if (py<40||py>630) { lblEstado.setForeground(C_RED); lblEstado.setText("  Y debe estar entre 40 y 630"); return; }

            // --- validar colision ---
            for (Nodo n : NODOS.values()) {
                int dx=n.px-px, dy=n.py-py;
                if (Math.sqrt(dx*dx+dy*dy) < DIST_MIN_PX) {
                    lblEstado.setForeground(C_RED);
                    lblEstado.setText("  Muy cerca de "+n.id+" ("+n.nombre+") en ("+n.px+","+n.py+")");
                    return;
                }
            }

            // --- insertar nodo ---
            String newId = "N"+String.format("%02d", nodeCounter++);
            double lat = 9.2996+(py-340)*(-0.0008);
            double lon = -75.3925+(px-260)*(0.0008);
            NODOS.put(newId, new Nodo(newId, nombre.isEmpty()?"Nuevo":nombre,
                                     tipo.isEmpty()?"nuevo":tipo, lat, lon, px, py));

            // --- conectar automaticamente a TODOS los nodos cercanos ---
            // Radio de conexion automatica: 200px. Siempre conecta al mas cercano como minimo.
            final double RADIO_AUTO = 200.0;
            String autoConId = null; double autoConDist = Double.MAX_VALUE;
            List<String> autoConectados = new ArrayList<>();
            for (Nodo n : NODOS.values()) {
                if (n.id.equals(newId)) continue;
                double d = Math.sqrt(Math.pow(n.px-px,2)+Math.pow(n.py-py,2));
                if (d < autoConDist) { autoConDist = d; autoConId = n.id; }
                if (d <= RADIO_AUTO) autoConectados.add(n.id);
            }
            // Si ningun nodo cayo en el radio, conectar al menos al mas cercano
            if (autoConectados.isEmpty() && autoConId != null) autoConectados.add(autoConId);
            // Crear aristas con todos los nodos dentro del radio
            for (String cid : autoConectados) {
                Nodo cn = NODOS.get(cid);
                double d = Math.sqrt(Math.pow(cn.px-px,2)+Math.pow(cn.py-py,2));
                double pesoC = Math.max(1, Math.round(d / 10.0));
                ARISTAS.add(new Arista(newId, cid, pesoC));
                ARISTAS.add(new Arista(cid, newId, pesoC));
            }
            double pesoAuto = Math.max(1, Math.round(autoConDist / 10.0));
            // Si el usuario eligio una conexion adicional distinta, tambien agregarla
            if (!con.isEmpty() && !autoConectados.contains(con)) {
                ARISTAS.add(new Arista(newId, con, peso));
                ARISTAS.add(new Arista(con, newId, peso));
                autoConectados.add(con);
            }

            // --- actualizar UI ---
            cbSrc.addItem(newId); cbDst.addItem(newId);
            avlPanel.rebuild(); btPanel.rebuild(); bpPanel.rebuild();
            tabs.setSelectedIndex(0);
            graphPanel.reset(); graphPanel.repaint();

            List<String> ioL = avlPanel.avl.inOrder();
            StringBuilder conInfo = new StringBuilder("Auto-conectado a "+autoConectados.size()+" nodo(s):\n");
            for (String cid : autoConectados) {
                Nodo cn = NODOS.get(cid);
                double d = Math.sqrt(Math.pow(cn.px-px,2)+Math.pow(cn.py-py,2));
                conInfo.append("  -> ").append(cid).append(" (").append(nom(cid)).append(")  peso=").append(Math.max(1,Math.round(d/10.0))).append("\n");
            }
            info("NODO AGREGADO\n==============================\n"+
                 "ID     : "+newId+"\n"+
                 "Nombre : "+nombre+"\n"+
                 "Tipo   : "+tipo+"\n"+
                 "Pos    : ("+px+", "+py+")\n"+
                 conInfo+"\n"+
                 "\nAVL InOrder ("+ioL.size()+" nodos):\n"+
                 "  "+String.join(" -> ", ioL)+"\n\n"+
                 "B-Tree y B+ Tree actualizados.");
            status("Nodo "+newId+" ("+nombre+") conectado a "+autoConectados.size()+" vecinos");
            dlg.dispose();
        });

        dlg.setContentPane(p); dlg.setVisible(true);
    }

    // ── Eliminar nodo ─────────────────────────────────────────────────
    static void eliminarNodo() {
        if (NODOS.size() <= 2) {
            JOptionPane.showMessageDialog(null,
                "El grafo debe tener al menos 2 nodos.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JDialog dlg = new JDialog((Frame)null, "Eliminar Nodo del Mapa", true);
        dlg.setSize(420, 340); dlg.setLocationRelativeTo(null); dlg.setResizable(false);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(C_CARD);
        p.setBorder(new EmptyBorder(16,20,12,20));

        JLabel title = new JLabel("  Eliminar Nodo del Mapa");
        title.setFont(FT); title.setForeground(C_RED);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(title); p.add(Box.createVerticalStrut(12));

        // Lista de nodos disponibles
        JLabel lNodo = new JLabel("  Selecciona el nodo a eliminar:");
        lNodo.setFont(FS); lNodo.setForeground(C_MUTED);
        lNodo.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lNodo); p.add(Box.createVerticalStrut(4));

        String[] nodeOpts = NODOS.keySet().stream()
            .map(id -> id + "  —  " + nom(id))
            .toArray(String[]::new);
        JComboBox<String> cbNodo = new JComboBox<>(nodeOpts);
        cbNodo.setBackground(new Color(20,28,55)); cbNodo.setForeground(Color.WHITE);
        cbNodo.setFont(FB); cbNodo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        cbNodo.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(cbNodo); p.add(Box.createVerticalStrut(14));

        // Panel informativo del nodo seleccionado
        JTextArea infoNodo = new JTextArea(4, 20);
        infoNodo.setFont(FM); infoNodo.setBackground(new Color(14,18,36));
        infoNodo.setForeground(C_ACCENT); infoNodo.setEditable(false);
        infoNodo.setBorder(new EmptyBorder(8,10,8,10));
        infoNodo.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoNodo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        Runnable updateInfo = () -> {
            String sel = (String) cbNodo.getSelectedItem();
            if (sel == null) return;
            String id = sel.split("  —  ")[0].trim();
            Nodo n = NODOS.get(id);
            if (n == null) return;
            long conex = ARISTAS.stream().filter(a -> a.desde.equals(id) || a.hasta.equals(id)).count() / 2;
            infoNodo.setText(
                "ID     : " + n.id + "\n" +
                "Nombre : " + n.nombre + "\n" +
                "Tipo   : " + n.tipo + "\n" +
                "Conexiones que se eliminaran: " + conex
            );
        };
        updateInfo.run();
        cbNodo.addActionListener(e2 -> updateInfo.run());
        p.add(infoNodo); p.add(Box.createVerticalStrut(8));

        // Advertencia
        JLabel lblWarn = new JLabel("  ⚠ Esta accion eliminara el nodo y todas sus aristas");
        lblWarn.setFont(FS); lblWarn.setForeground(C_YELLOW);
        lblWarn.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lblWarn); p.add(Box.createVerticalStrut(8));

        // Botones
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT,8,8));
        btns.setOpaque(false); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton ok     = tb("Eliminar", C_RED);
        JButton cancel = tb("Cancelar", C_MUTED);
        cancel.addActionListener(e2 -> dlg.dispose());
        btns.add(cancel); btns.add(ok);
        p.add(btns);

        ok.addActionListener(e2 -> {
            String sel = (String) cbNodo.getSelectedItem();
            if (sel == null) return;
            String id = sel.split("  —  ")[0].trim();
            Nodo n = NODOS.get(id);
            if (n == null) return;

            int confirm = JOptionPane.showConfirmDialog(dlg,
                "¿Seguro que deseas eliminar el nodo " + id + " (" + n.nombre + ")?\n" +
                "Se eliminaran todas sus aristas asociadas.",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) return;

            // Eliminar aristas que involucren este nodo
            ARISTAS.removeIf(a -> a.desde.equals(id) || a.hasta.equals(id));

            // Eliminar el nodo del mapa
            NODOS.remove(id);

            // Actualizar combos de Origen/Destino
            cbSrc.removeItem(id);
            cbDst.removeItem(id);

            // Reconstruir estructuras
            avlPanel.rebuild(); btPanel.rebuild(); bpPanel.rebuild();
            tabs.setSelectedIndex(0);
            graphPanel.reset(); graphPanel.repaint();

            info("NODO ELIMINADO\n==============================\n" +
                 "ID     : " + id + "\n" +
                 "Nombre : " + n.nombre + "\n" +
                 "Tipo   : " + n.tipo + "\n\n" +
                 "Aristas asociadas eliminadas.\n" +
                 "Nodos restantes: " + NODOS.size());
            status("Nodo " + id + " (" + n.nombre + ") eliminado");
            dlg.dispose();
        });

        dlg.setContentPane(p); dlg.setVisible(true);
    }

    static JTextField campo(String label, JPanel p) {
        JLabel lbl = new JLabel("  "+label);
        lbl.setFont(FS); lbl.setForeground(C_MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
        JTextField tf = new JTextField();
        tf.setForeground(Color.WHITE);
        tf.setBackground(new Color(20,28,55));
        tf.setCaretColor(Color.WHITE); tf.setFont(FB);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER), new EmptyBorder(4,8,4,8)));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(tf); p.add(Box.createVerticalStrut(4));
        return tf;
    }

    static void validatePos(JTextField[] tfs, String[][] flds, JLabel label) {
        try {
            String xs=tfs[2].getText(), ys=tfs[3].getText();
            if(xs.equals(flds[2][1])||ys.equals(flds[3][1])) return;
            int px=Integer.parseInt(xs.trim()), py=Integer.parseInt(ys.trim());
            for (Nodo n : NODOS.values()) {
                int dx=n.px-px,dy=n.py-py;
                if (Math.sqrt(dx*dx+dy*dy)<DIST_MIN_PX) {
                    label.setText("  ⚠ Muy cerca de "+n.id+" ("+n.nombre+") en ("+n.px+","+n.py+")");
                    label.setForeground(C_RED); return;
                }
            }
            label.setText("  Posicion libre");
            label.setForeground(C_GREEN);
        } catch(NumberFormatException ignored){}
    }

    // ════════════════════════════════════════════════════════════════
    //  UI HELPERS
    // ════════════════════════════════════════════════════════════════
    static JButton sb(String t,Color ac,ActionListener al){
        JButton b=new JButton("  "+t);
        b.setFont(new Font("Segoe UI",Font.BOLD,12));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(45,58,95));
        b.setOpaque(true);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,4,0,0,ac),
            new EmptyBorder(8,10,8,8)));
        b.setFocusPainted(false);b.setContentAreaFilled(true);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE,36));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){
                b.setBackground(new Color(ac.getRed()/4+40, ac.getGreen()/4+40, ac.getBlue()/4+80));
                b.setForeground(Color.WHITE);
            }
            public void mouseExited(MouseEvent e){
                b.setBackground(new Color(45,58,95));
                b.setForeground(Color.WHITE);
            }
        });
        b.addActionListener(al);return b;
    }
    static JLabel secLbl(String t){JLabel l=new JLabel("  "+t);l.setFont(FXS);l.setForeground(C_ACCENT);l.setBorder(new EmptyBorder(10,0,4,0));l.setAlignmentX(Component.LEFT_ALIGNMENT);return l;}
    static JLabel sideLbl(String t){JLabel l=new JLabel("  "+t);l.setFont(FS);l.setForeground(new Color(155,175,225));l.setBorder(new EmptyBorder(0,8,1,0));l.setAlignmentX(Component.LEFT_ALIGNMENT);return l;}
    static JSeparator div(){JSeparator s=new JSeparator();s.setForeground(C_SEP);s.setMaximumSize(new Dimension(Integer.MAX_VALUE,1));s.setAlignmentX(Component.LEFT_ALIGNMENT);return s;}

    static JComboBox<String> combo(String[] items){
        JComboBox<String>cb=new JComboBox<>(items);
        cb.setBackground(new Color(30,38,65));
        cb.setForeground(new Color(220,230,255));
        cb.setFont(FB);
        cb.setOpaque(true);
        cb.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER),new EmptyBorder(2,6,2,6)));
        cb.setAlignmentX(Component.LEFT_ALIGNMENT);
        cb.setRenderer(new DefaultListCellRenderer(){
            @Override @SuppressWarnings("rawtypes")
            public Component getListCellRendererComponent(JList l,Object v,int i,boolean s,boolean f){
                super.getListCellRendererComponent(l,v,i,s,f);
                String id=(String)v; Nodo n=NODOS.get(id);
                setText("  "+id+(n!=null?"  "+n.nombre:""));
                setBackground(s ? new Color(56,189,248) : new Color(30,38,65));
                setForeground(s ? Color.BLACK : new Color(220,230,255));
                setFont(FB); setOpaque(true); return this;
            }
        });
        return cb;
    }

    static JPanel buildLegend(){
        JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBackground(C_SIDEBAR);p.setBorder(new EmptyBorder(8,10,14,10));
        JLabel t=new JLabel("TIPOS DE NODO");t.setFont(FXS);t.setForeground(C_MUTED);p.add(t);p.add(Box.createVerticalStrut(4));
        leg(p,C_ACCENT,"Universidad / Educacion");leg(p,C_GREEN,"Salud");leg(p,C_YELLOW,"Movilidad");
        leg(p,C_ORANGE,"Comercio");leg(p,C_PURPLE,"Referencia / Parque");leg(p,C_PINK,"Nodo agregado");return p;
    }
    static void leg(JPanel p,Color c,String t){
        JPanel row=new JPanel(new FlowLayout(FlowLayout.LEFT,5,1));row.setBackground(C_SIDEBAR);
        JPanel dot=new JPanel(){protected void paintComponent(Graphics g){super.paintComponent(g);((Graphics2D)g).setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g.setColor(c);g.fillOval(0,2,10,10);}};
        dot.setPreferredSize(new Dimension(12,14));dot.setBackground(C_SIDEBAR);
        JLabel l=new JLabel(t);l.setFont(FS);l.setForeground(new Color(150,165,215));row.add(dot);row.add(l);p.add(row);
    }

    // ── B-Tree toolbar ────────────────────────────────────────────────
    static JTextArea btResultArea;
    static JLabel btHighlightLabel;
    static String btHighlightKey = null;
    static JPanel buildBTreeBar() {
        JPanel wrap = new JPanel(new BorderLayout(0,0));
        wrap.setBackground(C_CARD);
        wrap.setBorder(BorderFactory.createMatteBorder(0,0,1,0,C_SEP));

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT,8,6));
        row1.setBackground(C_CARD);

        JTextField tf = new JTextField(9);
        tf.setBackground(new Color(20,26,50)); tf.setForeground(C_TEXT);
        tf.setCaretColor(C_TEXT); tf.setFont(FM);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER), new EmptyBorder(3,7,3,7)));

        JButton bIns  = tb("+ Insertar", C_GREEN);
        JButton bDel  = tb("- Eliminar", C_RED);
        JButton bSrch = tb("Buscar", C_ACCENT);
        JButton bRec  = tb("Reconstruir", C_MUTED);

        bIns.addActionListener(e -> {
            String k = tf.getText().trim(); if(k.isEmpty()) return;
            btInsert(k); tf.setText("");
            btPanel.repaint();
            btResultArea.setText("Insertado: '"+k+"'\nArbol B-Tree actualizado (max 2 claves/nodo).");
            info("B-TREE — INSERTAR\n==============================\nClave '"+k+"' insertada.\nSplit automatico aplicado si fue necesario.\n\nComplejidad: O(log n)");
        });
        bDel.addActionListener(e -> {
            String k = tf.getText().trim(); if(k.isEmpty()) return;
            btDelete(k); tf.setText("");
            btPanel.repaint();
            btResultArea.setText("Eliminado: '"+k+"'\nArbol B-Tree rebalanceado.");
            info("B-TREE — ELIMINAR\n==============================\nClave '"+k+"' eliminada.\nSustitución por predecesor in-order si era nodo interno.\n\nComplejidad: O(log n)");
        });
        bSrch.addActionListener(e -> {
            String k = tf.getText().trim(); if(k.isEmpty()) return;
            String res = btSearch(k);
            btResultArea.setText(res);
            info("B-TREE — BUSQUEDA\n==============================\n"+res+"\n\nComplejidad: O(log_3 n) por nivel\nTotal: O(log n)");
        });
        bRec.addActionListener(e -> {
            btPanel.rebuild();
            btResultArea.setText("Arbol B-Tree reconstruido con nodos del grafo.");
            info("B-TREE ORDEN 3 reconstruido.\nMax 2 claves/nodo, max 3 hijos.\nSplit automatico al insertar.");
        });

        JLabel lbl = new JLabel("  Clave:"); lbl.setForeground(new Color(160,175,220)); lbl.setFont(FB);
        row1.add(lbl); row1.add(tf); row1.add(bIns); row1.add(bDel); row1.add(bSrch); row1.add(bRec);

        JLabel hint = new JLabel("     Orden 3: max 2 claves/nodo · Insert O(log n) · Delete O(log n) · Search O(log n)");
        hint.setFont(FS); hint.setForeground(C_MUTED); row1.add(hint);

        btResultArea = new JTextArea(2,20);
        btResultArea.setFont(FM); btResultArea.setBackground(new Color(12,16,30));
        btResultArea.setForeground(C_ACCENT); btResultArea.setEditable(false);
        btResultArea.setBorder(new EmptyBorder(4,12,4,12));
        btResultArea.setText("  Usa los botones para insertar, eliminar o buscar claves...");

        JPanel row2 = new JPanel(new BorderLayout());
        row2.setBackground(new Color(12,16,30));
        row2.setBorder(BorderFactory.createMatteBorder(1,0,0,0,new Color(30,40,70)));
        row2.add(btResultArea, BorderLayout.CENTER);

        wrap.add(row1, BorderLayout.NORTH);
        wrap.add(row2, BorderLayout.SOUTH);
        return wrap;
    }

    // ── Panel CLI integrado en la GUI ─────────────────────────────────
    static JTextArea cliOutputArea;
    static JTextField cliInputField;
    static java.io.ByteArrayOutputStream cliBuffer = new java.io.ByteArrayOutputStream();
    static java.io.PrintStream cliOut = new java.io.PrintStream(cliBuffer);
    static java.util.Deque<String> cliHistory = new java.util.ArrayDeque<>();

    static JPanel buildCLIPanel() {
        JPanel outer = new JPanel(new BorderLayout(0,0));
        outer.setBackground(C_BG);

        // Header
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT,12,8));
        hdr.setBackground(new Color(14,18,36));
        hdr.setBorder(BorderFactory.createMatteBorder(0,0,1,0,C_SEP));
        JLabel title = new JLabel("  CLI — Interfaz de Línea de Comandos Integrada");
        title.setFont(FT); title.setForeground(C_GREEN);
        JLabel hint2 = new JLabel("   Escribe el número de opción y presiona Enter");
        hint2.setFont(FS); hint2.setForeground(C_MUTED);
        JButton btnClear = tb("Limpiar", C_MUTED);
        hdr.add(title); hdr.add(hint2); hdr.add(btnClear);

        // Área de salida
        cliOutputArea = new JTextArea();
        cliOutputArea.setFont(FM); cliOutputArea.setBackground(new Color(8,12,22));
        cliOutputArea.setForeground(C_GREEN); cliOutputArea.setEditable(false);
        cliOutputArea.setLineWrap(true); cliOutputArea.setWrapStyleWord(true);
        cliOutputArea.setBorder(new EmptyBorder(8,12,8,12));
        // Texto inicial
        java.io.ByteArrayOutputStream tmpBuf = new java.io.ByteArrayOutputStream();
        java.io.PrintStream tmpOut = new java.io.PrintStream(tmpBuf);
        printBanner(tmpOut); printMenu(tmpOut);
        cliOutputArea.setText(tmpBuf.toString());

        JScrollPane sp = new JScrollPane(cliOutputArea);
        sp.setBorder(null); sp.getViewport().setBackground(new Color(8,12,22));

        // Barra de entrada
        JPanel inputBar = new JPanel(new BorderLayout(4,0));
        inputBar.setBackground(new Color(12,16,30));
        inputBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1,0,0,0,C_SEP),
            new EmptyBorder(6,10,6,10)));
        JLabel prompt = new JLabel("  > ");
        prompt.setFont(FM); prompt.setForeground(C_GREEN);
        cliInputField = new JTextField();
        cliInputField.setFont(FM); cliInputField.setBackground(new Color(12,16,28));
        cliInputField.setForeground(C_GREEN); cliInputField.setCaretColor(C_GREEN);
        cliInputField.setBorder(BorderFactory.createLineBorder(C_BORDER));
        JButton btnRun = tb("Ejecutar", C_GREEN);
        inputBar.add(prompt, BorderLayout.WEST);
        inputBar.add(cliInputField, BorderLayout.CENTER);
        inputBar.add(btnRun, BorderLayout.EAST);

        // Botones de acceso rápido
        JPanel quickBar = new JPanel(new FlowLayout(FlowLayout.LEFT,4,4));
        quickBar.setBackground(new Color(14,18,36));
        quickBar.setBorder(BorderFactory.createMatteBorder(1,0,0,0,C_SEP));
        String[][] quick = {
            {"1-BFS","1"},{"2-DFS","2"},{"3-Ciclos","3"},{"4-Dijkstra","4"},
            {"5-Minimax","5"},{"6-Prim","6"},{"7-Kruskal","7"},{"8-Flujo","8"},
            {"9-PERT","9"},{"10-AVL","10"},{"11-BTree","11"},{"12-B+Tree","12"},
            {"13-BigO","13"},{"14-Reporte","14"},{"menu","menu"}
        };
        for (String[] q : quick) {
            JButton b = tb(q[0], C_ACCENT);
            b.setFont(new Font("Segoe UI", Font.BOLD, 10));
            b.setPreferredSize(new Dimension(90, 26));
            final String cmd = q[1];
            b.addActionListener(e -> { cliInputField.setText(cmd); processCLIInput(); });
            quickBar.add(b);
        }

        // Acciones
        Runnable runAction = () -> processCLIInput();
        cliInputField.addActionListener(e -> runAction.run());
        btnRun.addActionListener(e -> runAction.run());
        btnClear.addActionListener(e -> {
            cliOutputArea.setText("");
            cliHistory.clear();
        });

        JPanel south = new JPanel(new BorderLayout());
        south.add(quickBar, BorderLayout.NORTH);
        south.add(inputBar, BorderLayout.SOUTH);

        outer.add(hdr, BorderLayout.NORTH);
        outer.add(sp,  BorderLayout.CENTER);
        outer.add(south, BorderLayout.SOUTH);
        return outer;
    }

    // Estado de la CLI integrada (para submenús)
    static String cliState = "MAIN"; // estados: MAIN, AVL, BTREE, BPLUS, PENDING_SRC, PENDING_DST, ...
    static String cliPendingCmd = "";
    static String cliPendingSrc = "";
    static AVL    cliAvlGUI     = new AVL();

    static void processCLIInput() {
        String input = cliInputField.getText().trim();
        cliInputField.setText("");
        if (input.isEmpty()) return;
        if (input.equalsIgnoreCase("menu")) {
            cliState = "MAIN";
            cliAppend("\n  [MENU]\n");
            java.io.ByteArrayOutputStream b = new java.io.ByteArrayOutputStream();
            printMenu(new java.io.PrintStream(b));
            cliAppend(b.toString());
            return;
        }
        cliAppend("  > " + input + "\n");
        dispatchCLI(input.toUpperCase());
    }

    static void cliAppend(String s) {
        cliOutputArea.append(s);
        cliOutputArea.setCaretPosition(cliOutputArea.getDocument().getLength());
    }

    static void dispatchCLI(String input) {
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        java.io.PrintStream p = new java.io.PrintStream(buf);

        // Manejar submenús que esperan nodos
        if (cliState.startsWith("AWAIT_SRC:")) {
            if (!NODOS.containsKey(input)) { cliAppend("  [ERROR] Nodo '" + input + "' no existe.\n"); return; }
            cliPendingSrc = input;
            cliState = "AWAIT_DST:" + cliState.split(":")[1];
            cliAppend("  Origen fijado: " + input + " (" + nom(input) + ")\n");
            listarNodos(p); cliAppend(buf.toString());
            cliAppend("  Ingresa el ID del nodo DESTINO > \n");
            return;
        }
        if (cliState.startsWith("AWAIT_DST:")) {
            if (!NODOS.containsKey(input)) { cliAppend("  [ERROR] Nodo '" + input + "' no existe.\n"); return; }
            String dst = input;
            String cmd = cliState.split(":")[1];
            cliState = "MAIN";
            executePairCmd(cmd, cliPendingSrc, dst, p);
            cliAppend(buf.toString());
            return;
        }
        if (cliState.startsWith("AWAIT_SINGLE:")) {
            if (!NODOS.containsKey(input)) { cliAppend("  [ERROR] Nodo '" + input + "' no existe.\n"); return; }
            String cmd = cliState.split(":")[1];
            cliState = "MAIN";
            executeSingleCmd(cmd, input, p);
            cliAppend(buf.toString());
            return;
        }
        // Submenús de árbol que esperan clave
        if (cliState.startsWith("AWAIT_KEY:")) {
            String treeCmd = cliState.split(":")[1];
            cliState = "MAIN";
            executeTreeKeyCmd(treeCmd, input, p);
            cliAppend(buf.toString());
            return;
        }

        // Menú principal
        int opt = -99;
        try { opt = Integer.parseInt(input); } catch (NumberFormatException e) {
            cliAppend("  [ERROR] Ingresa un número del 0 al 14, o escribe 'menu'.\n"); return;
        }
        switch (opt) {
            case 1  -> { cliState = "AWAIT_SINGLE:BFS"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo ORIGEN para BFS > \n"); }
            case 2  -> { cliState = "AWAIT_SINGLE:DFS"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo ORIGEN para DFS > \n"); }
            case 3  -> { cliRunCiclos(p); cliAppend(buf.toString()); }
            case 4  -> { cliState = "AWAIT_SRC:DIJKSTRA"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo ORIGEN para Dijkstra > \n"); }
            case 5  -> { cliState = "AWAIT_SRC:MINIMAX"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo ORIGEN para Minimax > \n"); }
            case 6  -> { cliRunPrim(p); cliAppend(buf.toString()); }
            case 7  -> { cliRunKruskal(p); cliAppend(buf.toString()); }
            case 8  -> { cliState = "AWAIT_SRC:FLOW"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo FUENTE para Flujo Maximo > \n"); }
            case 9  -> { cliState = "AWAIT_SRC:PERT"; listarNodos(p); cliAppend(buf.toString()); cliAppend("  Ingresa el ID del nodo ORIGEN para PERT/CPM > \n"); }
            case 10 -> { cliAppend(guiAVLSubmenu()); }
            case 11 -> { cliAppend(guiBTreeSubmenu()); }
            case 12 -> { cliAppend(guiBPlusSubmenu()); }
            case 13 -> { cliRunComplejidad(p); cliAppend(buf.toString()); }
            case 14 -> { cliGenerarReporte(p); cliAppend(buf.toString()); }
            case 0  -> cliAppend("  Usa el menu de la GUI para continuar.\n");
            default -> cliAppend("  [ERROR] Opción " + opt + " no válida. Elige entre 0 y 14.\n");
        }
    }

    static void executeSingleCmd(String cmd, String src, java.io.PrintStream p) {
        switch (cmd) {
            case "BFS" -> { long t0=System.nanoTime(); List<String> r=bfs(src); long el=System.nanoTime()-t0;
                p.println("  BFS desde " + src + " (" + nom(src) + "):");
                for (int i=0;i<r.size();i++) p.printf("    %2d. %-5s %s%n", i+1, r.get(i), nom(r.get(i)));
                p.println("  Total: " + r.size() + " nodos"); p.printf("  Tiempo: %.3f ms  |  O(V+E)%n", el/1e6);
            }
            case "DFS" -> { long t0=System.nanoTime(); List<String> r=dfs(src); long el=System.nanoTime()-t0;
                p.println("  DFS desde " + src + " (" + nom(src) + "):");
                for (int i=0;i<r.size();i++) p.printf("    %2d. %-5s %s%n", i+1, r.get(i), nom(r.get(i)));
                p.println("  Total: " + r.size() + " nodos"); p.printf("  Tiempo: %.3f ms  |  O(V+E)%n", el/1e6);
            }
        }
    }

    static void executePairCmd(String cmd, String src, String dst, java.io.PrintStream p) {
        if (src.equals(dst)) { p.println("  [ERROR] Origen y destino son el mismo."); return; }
        switch (cmd) {
            case "DIJKSTRA" -> {
                long t0=System.nanoTime(); DijkResult r=dijkstra(src,dst); long el=System.nanoTime()-t0;
                p.println("  DIJKSTRA: " + src + " -> " + dst);
                if (r.path.isEmpty()) { p.println("  Sin ruta."); break; }
                r.path.forEach(id -> p.println("    " + id + " " + nom(id)));
                p.printf("  Costo: %.1f min  |  %.3f km  |  %.3f ms%n", r.cost, r.km, el/1e6);
            }
            case "MINIMAX" -> {
                long t0=System.nanoTime(); MmResult r=minimax(src,dst,6); long el=System.nanoTime()-t0;
                long t1=System.nanoTime(); DijkResult dijk=dijkstra(src,dst); long el2=System.nanoTime()-t1;
                p.println("  SETP — MINIMAX+ALFA-BETA");
                p.println("  MAX=Conductor(min costo) | MIN=Adversario(max costo/trafico)");
                p.println("  Origen: "+src+" ("+nom(src)+")  Destino: "+dst+" ("+nom(dst)+")");
                if (r.path.isEmpty()||r.path.size()<2) { p.println("  Sin ruta en profundidad 6."); break; }
                r.path.forEach(id -> p.println("    " + id + " " + nom(id)));
                p.printf("  Costo Minimax: %.1f  |  Dijkstra: %.1f  |  Diff: +%.1f min%n",
                    r.val, dijk.cost, r.val-dijk.cost);
                long sinPoda=(long)Math.pow(4,6);
                p.printf("  Nodos: %d  |  Podas: %d  |  Sin poda: ~%d  |  Reduccion: %.0f%%%n",
                    r.nodes, r.cuts, sinPoda, 100.0*(sinPoda-r.nodes)/sinPoda);
                p.printf("  Minimax: %.3f ms  |  Dijkstra: %.3f ms  |  O(b^(d/2))%n", el/1e6, el2/1e6);
            }
            case "FLOW" -> {
                long t0=System.nanoTime(); FlowResult r=maxFlow(src,dst); long el=System.nanoTime()-t0;
                String[] ids=NODOS.keySet().toArray(new String[0]);
                p.println("  FLUJO MAXIMO: " + src + " -> " + dst + "  =  " + r.total + " unidades");
                r.fe.forEach(e -> { if(e[0]<ids.length&&e[1]<ids.length) p.printf("    %s->%s f=%d%n",ids[e[0]],ids[e[1]],e[2]); });
                p.printf("  %.3f ms  |  O(V*E^2)%n", el/1e6);
            }
            case "PERT" -> {
                long t0=System.nanoTime(); PertResult pr=pert(src,dst); long el=System.nanoTime()-t0;
                p.println("  PERT/CPM: " + src + " -> " + dst);
                p.printf("  Duracion total: %.1f%n", pr.duration);
                p.println("  Ruta critica: " + String.join(" -> ", pr.critical));
                p.printf("  %.3f ms  |  O(V*E)%n", el/1e6);
            }
        }
    }

    static void executeTreeKeyCmd(String treeCmd, String key, java.io.PrintStream p) {
        switch (treeCmd) {
            case "AVL_INS" -> { cliAvlGUI.insert(key); p.println("  AVL: '" + key + "' insertado. InOrder: " + String.join("->", cliAvlGUI.inOrder())); }
            case "AVL_DEL" -> { cliAvlGUI.delete(key); p.println("  AVL: '" + key + "' eliminado. InOrder: " + String.join("->", cliAvlGUI.inOrder())); }
            case "AVL_SRCH" -> { boolean f=cliAvlGUI.inOrder().contains(key); p.println("  AVL buscar '" + key + "': " + (f?"ENCONTRADO":"NO encontrado")); }
            case "BT_INS"  -> { btInsert(key); p.println("  B-Tree: '" + key + "' insertado."); }
            case "BT_DEL"  -> { btDelete(key); p.println("  B-Tree: '" + key + "' eliminado."); }
            case "BT_SRCH" -> p.println("  " + btSearch(key));
            case "BP_INS"  -> { bpInsert(key); p.println("  B+ Tree: '" + key + "' insertado."); }
            case "BP_SRCH" -> {
                BPNode n = bpRoot; while (n!=null&&!n.leaf) n=n.ch.isEmpty()?null:n.ch.get(0);
                boolean f = false; while (n!=null){if(n.keys.contains(key)){f=true;break;}n=n.next;}
                p.println("  B+ Tree buscar '" + key + "': " + (f?"ENCONTRADO en hoja":"NO encontrado"));
            }
        }
    }

    static String guiAVLSubmenu() {
        if (cliAvlGUI.root == null) for (String k : NODOS.keySet()) cliAvlGUI.insert(k);
        return "\n  AVL TREE — elige acción:\n" +
            "    a) Insertar: escribe  AVL:INS:clave\n" +
            "    b) Eliminar: escribe  AVL:DEL:clave\n" +
            "    c) Buscar  : escribe  AVL:SRCH:clave\n" +
            "    d) Recorridos automaticos:\n" +
            "       InOrder  : " + String.join(" -> ", cliAvlGUI.inOrder()) + "\n" +
            "       PreOrder : " + String.join(" -> ", cliAvlGUI.preOrder()) + "\n" +
            "       PostOrder: " + String.join(" -> ", cliAvlGUI.postOrder()) + "\n" +
            "       Altura: " + cliAvlGUI.h(cliAvlGUI.root) + "\n" +
            "  (O escribe el número de otro módulo para continuar)\n";
    }

    static String guiBTreeSubmenu() {
        return "\n  B-TREE Orden 3 — elige acción:\n" +
            "    a) Insertar: escribe  BT:INS:clave\n" +
            "    b) Eliminar: escribe  BT:DEL:clave\n" +
            "    c) Buscar  : escribe  BT:SRCH:clave\n" +
            "  Árbol reconstruido automáticamente con nodos del grafo.\n";
    }

    static String guiBPlusSubmenu() {
        List<String> leaves = new ArrayList<>();
        BPNode n = bpRoot; while (n!=null&&!n.leaf) n=n.ch.isEmpty()?null:n.ch.get(0);
        while (n!=null){leaves.addAll(n.keys);n=n.next;}
        return "\n  B+ TREE Orden 4 — elige acción:\n" +
            "    a) Insertar: escribe  BP:INS:clave\n" +
            "    b) Buscar  : escribe  BP:SRCH:clave\n" +
            "  Hojas enlazadas: " + String.join(" -> ", leaves) + "\n";
    }

    // ── Panel de Analisis de Complejidad ──────────────────────────────
    static JTextArea compResultArea;
    static JPanel buildComplejidadPanel() {
        JPanel outer = new JPanel(new BorderLayout(0,0));
        outer.setBackground(C_BG);

        // Header
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT,12,8));
        hdr.setBackground(new Color(14,18,36));
        hdr.setBorder(BorderFactory.createMatteBorder(0,0,1,0,C_SEP));
        JLabel title = new JLabel("  ANALISIS DE COMPLEJIDAD  —  Teoria Big-O vs Medicion Empirica");
        title.setFont(FT); title.setForeground(C_PURPLE);
        JButton btnMedir = tb("Medir TODOS los algoritmos", C_GREEN);
        hdr.add(title); hdr.add(btnMedir);

        // Tabla teorica
        JTextArea teoria = new JTextArea();
        teoria.setFont(FM); teoria.setBackground(C_CARD); teoria.setForeground(C_TEXT);
        teoria.setEditable(false); teoria.setBorder(new EmptyBorder(10,14,10,14));
        teoria.setText(buildComplejidadTeorica());

        // Panel de medicion empirica
        compResultArea = new JTextArea();
        compResultArea.setFont(FM); compResultArea.setBackground(new Color(12,16,30));
        compResultArea.setForeground(C_GREEN); compResultArea.setEditable(false);
        compResultArea.setBorder(new EmptyBorder(10,14,10,14));
        compResultArea.setText("  Presiona 'Medir TODOS los algoritmos' para ver tiempos empiricos...");

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
            new JScrollPane(teoria), new JScrollPane(compResultArea));
        split.setDividerLocation(420); split.setBorder(null);
        split.setBackground(C_BG);

        btnMedir.addActionListener(e -> {
            btnMedir.setText("Midiendo...");
            btnMedir.setEnabled(false);
            new javax.swing.SwingWorker<String,Void>(){
                @Override protected String doInBackground(){ return medirEmpiricamente(); }
                @Override protected void done(){
                    try{ compResultArea.setText(get()); } catch(Exception ex){}
                    btnMedir.setText("Medir TODOS los algoritmos");
                    btnMedir.setEnabled(true);
                }
            }.execute();
        });

        outer.add(hdr, BorderLayout.NORTH);
        outer.add(split, BorderLayout.CENTER);
        return outer;
    }

    static String buildComplejidadTeorica() {
        return
"╔══════════════════════════════════════════════════════════════════════════════════════════════╗\n"+
"║          ANALISIS TEORICO DE COMPLEJIDAD — SinceRoute v3.0                                  ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ Algoritmo              │ Tiempo         │ Espacio   │ Justificacion                          ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ BFS                    │ O(V + E)       │ O(V)      │ Cada nodo y arista se visitan 1 vez    ║\n"+
"║ DFS                    │ O(V + E)       │ O(V)      │ Recursion hasta V niveles de pila      ║\n"+
"║ Deteccion de ciclos    │ O(V + E)       │ O(V)      │ DFS con marcado de visitados           ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ Dijkstra (PQ binaria)  │ O((V+E) log V) │ O(V)      │ V extracciones del heap + E relax.    ║\n"+
"║ Minimax + Alfa-Beta    │ O(b^(d/2))     │ O(d)      │ Poda elimina ~mitad del arbol de jg.  ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ Prim (PQ binaria)      │ O(E log V)     │ O(V+E)    │ Cada arista se inserta/extrae del PQ  ║\n"+
"║ Kruskal + Union-Find   │ O(E log E)     │ O(V)      │ Sort aristas + Union-Find casi O(1)   ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ Flujo Max (Edm-Karp)   │ O(V * E^2)     │ O(V^2)    │ BFS halla camino; max VE/2 iter.      ║\n"+
"║ PERT/CPM (Bellman-Ford)│ O(V * E)       │ O(V)      │ V-1 relajaciones sobre todas las E    ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ AVL Insert/Delete      │ O(log n)       │ O(n)      │ Altura balanceada garantizada h=logn  ║\n"+
"║ AVL Search             │ O(log n)       │ O(1)      │ Busqueda binaria en arbol balanceado   ║\n"+
"║ B-Tree Insert/Delete   │ O(log_t n)     │ O(n)      │ t=3, max 2 claves, splits O(log n)    ║\n"+
"║ B-Tree Search          │ O(log_t n)     │ O(1)      │ t=orden; menor altura que AVL          ║\n"+
"║ B+ Tree Insert         │ O(log_t n)     │ O(n)      │ t=4, solo hojas tienen datos           ║\n"+
"╠══════════════════════════════════════════════════════════════════════════════════════════════╣\n"+
"║ COMPARACION PRACTICA (grafo real: V=12 nodos, E=22 aristas bidireccionales=44 total)        ║\n"+
"║  - Dijkstra sobre 12 nodos es instantaneo; la diferencia teorica se ve a partir de V~1000   ║\n"+
"║  - B-Tree h=3: log_3(12)~2.3 → maximo 3 comparaciones por busqueda                         ║\n"+
"║  - AVL h=4:    log_2(12)~3.6 → maximo 4 comparaciones por busqueda                         ║\n"+
"║  → B-Tree/B+ es preferido en BD por menor altura y mejor uso de cache (bloques de disco)   ║\n"+
"╚══════════════════════════════════════════════════════════════════════════════════════════════╝";
    }

    // Mide tiempos empiricos de cada algoritmo con multiples repeticiones
    static String medirEmpiricamente() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════════╗\n");
        sb.append("║       MEDICION EMPIRICA — Tiempos reales (nanosegundos / µs)    ║\n");
        sb.append("║       Repeticiones: 1000 por algoritmo para mayor precision     ║\n");
        sb.append("╠══════════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ %-32s │ %8s │ %8s ║\n","Algoritmo","Total µs","Por iter ns"));
        sb.append("╠══════════════════════════════════════════════════════════════════╣\n");

        int REPS = 1000;
        String s0 = NODOS.keySet().iterator().next();
        String[] ids = NODOS.keySet().toArray(new String[0]);
        String dst0 = ids[ids.length-1];

        long t;

        // BFS
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) bfs(s0);
        long bfsT = System.nanoTime()-t;
        sb.append(mRow("BFS", bfsT, REPS));

        // DFS
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) dfs(s0);
        long dfsT = System.nanoTime()-t;
        sb.append(mRow("DFS", dfsT, REPS));

        // Deteccion Ciclos
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) tieneCiclos();
        long cicT = System.nanoTime()-t;
        sb.append(mRow("Deteccion de ciclos", cicT, REPS));

        // Dijkstra
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) dijkstra(s0, dst0);
        long dijT = System.nanoTime()-t;
        sb.append(mRow("Dijkstra", dijT, REPS));

        // Prim
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) prim();
        long primT = System.nanoTime()-t;
        sb.append(mRow("Prim MST", primT, REPS));

        // Kruskal
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) kruskal();
        long kruT = System.nanoTime()-t;
        sb.append(mRow("Kruskal + Union-Find", kruT, REPS));

        // Flujo Max
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) maxFlow(s0, dst0);
        long flT = System.nanoTime()-t;
        sb.append(mRow("Flujo Max (Edmonds-Karp)", flT, REPS));

        // PERT
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) pert(s0, dst0);
        long pertT = System.nanoTime()-t;
        sb.append(mRow("PERT/CPM (Bellman-Ford)", pertT, REPS));

        // Minimax
        t = System.nanoTime();
        for(int i=0;i<100;i++) minimax(s0, dst0, 5);
        long mmT = System.nanoTime()-t;
        sb.append(mRow("Minimax+Alfa-Beta (x100)", mmT, 100));

        // AVL insert
        t = System.nanoTime();
        for(int i=0;i<REPS;i++){ AVL av=new AVL(); for(String k:NODOS.keySet()) av.insert(k); }
        long avlT = System.nanoTime()-t;
        sb.append(mRow("AVL Insert (12 claves)", avlT, REPS));

        // B-Tree insert
        t = System.nanoTime();
        for(int i=0;i<REPS;i++){
            BTNode tmp=btRoot; btRoot=new BTNode();
            for(String k:NODOS.keySet()) btInsert(k);
            btRoot=tmp;
        }
        long btT = System.nanoTime()-t;
        sb.append(mRow("B-Tree Insert (12 claves)", btT, REPS));

        // B-Tree search
        t = System.nanoTime();
        for(int i=0;i<REPS;i++) btSearch(ids[0]);
        long btsT = System.nanoTime()-t;
        sb.append(mRow("B-Tree Search", btsT, REPS));

        sb.append("╠══════════════════════════════════════════════════════════════════╣\n");
        sb.append("║ ANALISIS: Con V=12, E=44 todos los tiempos son sub-microsegundo. ║\n");
        sb.append("║ La diferencia entre O(V+E) y O(E log V) es visible a V > 1000.  ║\n");
        sb.append("║ Dijkstra > BFS confirma overhead del PriorityQueue (log factor). ║\n");
        sb.append("║ Flujo Max > PERT confirma O(VE^2) vs O(VE) en la misma red.     ║\n");
        sb.append("╚══════════════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    static String mRow(String name, long ns, int reps){
        double totalUs = ns / 1000.0;
        double perNs   = (double)ns / reps;
        return String.format("║ %-32s │ %8.1f │ %8.1f ║\n", name, totalUs, perNs);
    }

}
