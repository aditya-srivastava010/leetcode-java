class BrowserHistory {
    Deque<String> curhist;
    Deque<String> forhist;

    public BrowserHistory(String homepage) {
        curhist = new ArrayDeque<>();
        forhist = new ArrayDeque<>();
        curhist.push(homepage);
    }

    public void visit(String url) {
        curhist.push(url);
        while (!forhist.isEmpty()) {
            forhist.pop();
        }
    }

    public String back(int steps) {
        while (steps-- > 0) {
            if (curhist.size() > 1) {
                String back = curhist.pop();
                forhist.push(back);
            } else {
                break;
            }
        }
        return curhist.peek();
    }

    public String forward(int steps) {
        while (steps-- > 0) {
            if (!forhist.isEmpty()) {
                String ft = forhist.pop();
                curhist.push(ft);
            } else {
                break;
            }
        }

        return curhist.peek();
    }
}
