package App;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class OrderDAO {

    SessionFactory sessionFactory;

    public OrderDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void insert(Order order) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(order);
        transaction.commit();
        session.close();
    }

    public void getAll() {
        Session session = sessionFactory.openSession();
        List<Order> orders = session.createQuery("from Order", Order.class).list();
        for (Order order : orders) {
            System.out.println(order);
        }
        session.close();
    }

    public Order getById(int id) {
        Session session = sessionFactory.openSession();
        Order order = session.find(Order.class, id);
        session.close();
        if (order != null)
            return order;
        System.out.println("No item Found");
        return null;

    }

    public void Update(Order order) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.merge(order);
        transaction.commit();
        session.close();
    }

    public void Delete(int id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Order order = session.find(Order.class, id);

        if (order != null) {
            System.out.println(order);
            session.remove(order);
            System.out.println("Deleted Done");
        } else {
            System.out.println("Invalid Id");
        }
        transaction.commit();
        session.close();
    }


}
