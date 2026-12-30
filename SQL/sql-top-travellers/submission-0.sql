Select u.name,coalesce(Sum(r.distance),0) as travelled_distance
from users u
left join rides r on u.id=r.user_id
GRoup by u.id,u.name
ORDER BY travelled_distance desc, name asc